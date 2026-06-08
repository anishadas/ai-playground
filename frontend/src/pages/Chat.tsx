import { useState } from "react";
import { sendMessage } from "../api/chat";

type Message = {
  role: "user" | "assistant";
  text: string;
};

export default function Chat() {
  const [input, setInput] = useState("");

  const [messages, setMessages] = useState<Message[]>([]);

  async function ask() {
    if (!input.trim()) return;

    const userMessage = {
      role: "user",
      text: input,
    };

    setMessages((prev) => [...prev, userMessage]);

    const res = await sendMessage(input);

    const aiMessage = {
      role: "assistant",
      text: res.answer,
    };

    setMessages((prev) => [...prev, aiMessage]);

    setInput("");
  }

  return (
    <div
      style={{
        padding: "20px",
      }}
    >
      <h1>AI Playground</h1>

      <input value={input} onChange={(e) => setInput(e.target.value)} />

      <button onClick={ask}>Send</button>

      <div>
        {messages.map((msg, index) => (
          <div key={index}>
            <b>{msg.role}:</b> {msg.text}
          </div>
        ))}
      </div>
    </div>
  );
}
