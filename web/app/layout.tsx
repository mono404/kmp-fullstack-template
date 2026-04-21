import type {Metadata} from "next";
import {IBM_Plex_Mono, Sora} from "next/font/google";

import "./globals.css";

const sora = Sora({
  subsets: ["latin"],
  variable: "--font-sora",
});

const mono = IBM_Plex_Mono({
  subsets: ["latin"],
  weight: ["400", "500"],
  variable: "--font-mono",
});

export const metadata: Metadata = {
  title: "App Template",
  description:
    "App Template connects product, community, and operations across mobile and web.",
  openGraph: {
    title: "App Template",
    description:
      "A mobile-first product system backed by shared contracts, fast apps, and clear storytelling.",
    type: "website",
  },
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="en">
      <body className={`${sora.variable} ${mono.variable}`}>{children}</body>
    </html>
  );
}
