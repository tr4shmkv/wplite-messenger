import { useState } from "react";
import { useNavigate } from "react-router-dom";

import api from "@/services/api";

import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import {
  Card,
  CardContent,
  CardHeader,
  CardTitle,
} from "@/components/ui/card";

export default function Login() {
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const navigate = useNavigate();
    const handleLogin = async () => {
        try {
            const response = await api.post(
            "/api/auth/login",
            {
                email,
                password,
            }
            );
            localStorage.setItem(
            "user",
            JSON.stringify(response.data)
            );
            navigate("/chat");
        } catch (error) {
            console.error(error);
            alert("Invalid credentials");
        }
        };
  return (
    <div className="flex min-h-screen items-center justify-center bg-background">
      <Card className="w-[400px]">
        <CardHeader>
        <CardTitle className="text-center text-3xl font-black tracking-tight">
            WP <span className="text-primary">/</span> Lite
        </CardTitle>
        </CardHeader>
        <CardContent className="space-y-4">
        <Input
        placeholder="Email"
        value={email}
        onChange={(e) =>
            setEmail(e.target.value)
        }
        />
        <Input
        type="password"
        placeholder="Password"
        value={password}
        onChange={(e) =>
            setPassword(e.target.value)
        }
        />
          <Button className="w-full" onClick={handleLogin}>
            Login
          </Button>
        </CardContent>
      </Card>
    </div>
  );
}