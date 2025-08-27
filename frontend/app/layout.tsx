import type { Metadata } from 'next'
import { Inter } from 'next/font/google'
import './globals.css'

const inter = Inter({ subsets: ['latin'] })

export const metadata: Metadata = {
  title: 'Knowledge Platform - Decentralized Verification System',
  description: 'A comprehensive decentralized knowledge verification platform that combines blockchain, AI/ML, and expert verification to create a trusted, scalable system for authenticating content across multiple domains.',
  keywords: 'blockchain, AI, verification, knowledge, decentralized, healthcare, finance, education, legal, gaming',
  authors: [{ name: 'Knowledge Platform Team' }],
  robots: 'index, follow',
}

export const viewport = {
  width: 'device-width',
  initialScale: 1,
}

export default function RootLayout({
  children,
}: {
  children: React.ReactNode
}) {
  return (
    <html lang="en">
      <body className={inter.className}>
        <div className="min-h-screen bg-gradient-to-br from-slate-50 to-blue-50">
          {children}
        </div>
      </body>
    </html>
  )
}
