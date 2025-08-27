import axios from "axios";

export interface CreatePaymentIntentRequest {
  amount: number;
  currency: string;
}

export interface CreatePaymentIntentResponse {
  clientSecret: string;
}

export async function createPaymentIntent(request: CreatePaymentIntentRequest): Promise<CreatePaymentIntentResponse> {
  const res = await axios.post("http://localhost:8070/api/payments/create-payment-intent", request, {
    headers: {
      "Content-Type": "application/json",
      Accept: "*/*"
    }
  });
  return res.data;
}


