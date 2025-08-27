"use client";

import {useEffect, useState} from "react";
import {Elements, useElements, useStripe, CardElement} from "@stripe/react-stripe-js";
import {loadStripe, StripeElementsOptions} from "@stripe/stripe-js";
import {createPaymentIntent} from "@/app/core/services/payment.service";

const publishableKey = (process.env.NEXT_PUBLIC_STRIPE_PUBLISHABLE_KEY || process.env.STRIPE_PUBLIC_KEY) as string | undefined;
const stripePromise = publishableKey ? loadStripe(publishableKey) : Promise.resolve(null);

interface StripePaymentProps {
  amount: number;
  currency: string;
  onSuccess: (paymentIntentId: string) => void;
  onError: (message: string) => void;
}

function CheckoutForm({amount, currency, onSuccess, onError}: StripePaymentProps) {
  const stripe = useStripe();
  const elements = useElements();
  const [clientSecret, setClientSecret] = useState<string>("");
  const [loading, setLoading] = useState(false);
  const [cardholderName, setCardholderName] = useState("");
  const [email, setEmail] = useState("");
  const [message, setMessage] = useState<string>("");

  useEffect(() => {
    const init = async () => {
      try {
        const {clientSecret} = await createPaymentIntent({amount: Math.round(amount * 100), currency});
        setClientSecret(clientSecret);
      } catch (e) {
        onError("Impossible de créer le paiement");
      }
    };
    if (amount > 0) init();
  }, [amount, currency, onError]);

  const handlePay = async () => {
    if (!stripe || !elements || !clientSecret) return;
    setLoading(true);
    setMessage("");
    try {
      const result = await stripe.confirmCardPayment(clientSecret, {
        payment_method: {
          card: elements.getElement(CardElement)!,
          billing_details: {
            name: cardholderName || undefined,
            email: email || undefined
          }
        }
      });
      if (result.error) {
        const msg = result.error.message || "Paiement refusé";
        setMessage(msg);
        onError(msg);
      } else if (result.paymentIntent && result.paymentIntent.status === "succeeded") {
        onSuccess(result.paymentIntent.id);
        setMessage("✅ Paiement validé");
      }
    } catch (e) {
      const msg = "Erreur de traitement du paiement";
      setMessage(msg);
      onError(msg);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="space-y-3">
      {!publishableKey && (
        <div className="bg-yellow-50 border border-yellow-400 text-yellow-800 px-3 py-2 rounded">
          Clé Stripe manquante. Définissez NEXT_PUBLIC_STRIPE_PUBLISHABLE_KEY.
        </div>
      )}
      <div className="text-sm text-gray-600">Montant à payer: <span className="font-semibold">{amount.toFixed(2)} {currency.toUpperCase()}</span></div>
      <input
        type="text"
        placeholder="Nom du titulaire"
        className="w-full p-3 border rounded"
        value={cardholderName}
        onChange={(e) => setCardholderName(e.target.value)}
      />
      <input
        type="email"
        placeholder="Email"
        className="w-full p-3 border rounded"
        value={email}
        onChange={(e) => setEmail(e.target.value)}
      />
      <div className="p-3 border rounded">
        <CardElement options={{hidePostalCode: true}}/>
      </div>
      <button
        onClick={handlePay}
        disabled={!stripe || !clientSecret || loading}
        className="w-full bg-green-600 hover:bg-green-700 text-white py-3 rounded-lg font-medium disabled:opacity-60"
      >
        {loading ? "Paiement en cours..." : "Payer"}
      </button>
      {message && (
        <div className={`text-sm ${message.startsWith("✅") ? "text-green-700" : "text-red-600"}`}>{message}</div>
      )}
    </div>
  );
}

export default function StripePayment(props: StripePaymentProps) {
  const options: StripeElementsOptions = {appearance: {theme: "stripe"}, locale: "fr"};
  return (
    <Elements stripe={stripePromise} options={options}>
      <CheckoutForm {...props}/>
    </Elements>
  );
}


