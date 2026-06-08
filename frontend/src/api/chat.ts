import axios from "axios";

export async function sendMessage(
  message: string
) {

  const response =
    await axios.post(
      "http://localhost:8080/chat",
      {
        message
      }
    );

  return response.data;

}