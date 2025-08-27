import Link from 'next/link'
import { 
  ShieldCheckIcon, 
  CpuChipIcon, 
  UserGroupIcon, 
  GlobeAltIcon,
  ChartBarIcon,
  AcademicCapIcon,
  ScaleIcon,
  PuzzlePieceIcon,
  ArrowRightIcon,
  CheckCircleIcon
} from '@heroicons/react/24/outline'

export default function HomePage() {
  const features = [
    {
      icon: ShieldCheckIcon,
      title: 'Blockchain Immutability',
      description: 'All verified content is stored on immutable blockchain records with cryptographic proof of authenticity.'
    },
    {
      icon: CpuChipIcon,
      title: 'AI/ML Verification',
      description: 'Advanced machine learning models automatically analyze and verify content for accuracy and authenticity.'
    },
    {
      icon: UserGroupIcon,
      title: 'Expert Verification',
      description: 'Domain experts review and validate content, ensuring the highest standards of accuracy.'
    },
    {
      icon: GlobeAltIcon,
      title: 'Multi-Domain Support',
      description: 'Universal platform supporting healthcare, finance, education, legal, and gaming industries.'
    }
  ]

  const useCases = [
    {
      icon: ChartBarIcon,
      title: 'Healthcare',
      description: 'Medical research verification, clinical trial data, drug discovery validation',
      color: 'bg-blue-500'
    },
    {
      icon: AcademicCapIcon,
      title: 'Education',
      description: 'Credential verification, course material authentication, student assignments',
      color: 'bg-green-500'
    },
    {
      icon: ScaleIcon,
      title: 'Legal',
      description: 'Document verification, contract authenticity, regulatory compliance',
      color: 'bg-purple-500'
    },
    {
      icon: PuzzlePieceIcon,
      title: 'Gaming',
      description: 'NFT verification, gaming asset authentication, marketplace protection',
      color: 'bg-orange-500'
    }
  ]

  const benefits = [
    'Universal architecture for multiple domains',
    'Scalable microservices design',
    'Robust verification system',
    'Blockchain immutability',
    'AI/ML integration',
    'Multiple revenue streams'
  ]

  return (
    <div className="min-h-screen">
      {/* Hero Section */}
      <section className="relative overflow-hidden bg-gradient-to-br from-primary-900 via-primary-800 to-secondary-900 text-white">
        <div className="absolute inset-0 bg-black/20"></div>
        <div className="relative max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-24">
          <div className="text-center">
            <h1 className="text-4xl md:text-6xl font-bold mb-6">
              Decentralized Knowledge
              <span className="block text-gradient">Verification Platform</span>
            </h1>
            <p className="text-xl md:text-2xl text-primary-100 mb-8 max-w-3xl mx-auto">
              Combining blockchain, AI/ML, and expert verification to create a trusted, 
              scalable system for authenticating content across multiple domains.
            </p>
            <div className="flex flex-col sm:flex-row gap-4 justify-center">
              <Link href="/dashboard" className="btn-primary text-lg px-8 py-3">
                Get Started
                <ArrowRightIcon className="w-5 h-5 ml-2 inline" />
              </Link>
              <Link href="/demo" className="btn-secondary text-lg px-8 py-3">
                View Demo
              </Link>
            </div>
          </div>
        </div>
      </section>

      {/* Features Section */}
      <section className="py-20 bg-white">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-16">
            <h2 className="text-3xl md:text-4xl font-bold text-slate-900 mb-4">
              Revolutionary Verification Technology
            </h2>
            <p className="text-xl text-slate-600 max-w-3xl mx-auto">
              Our multi-layer verification system ensures the highest standards of content authenticity 
              and reliability across all supported domains.
            </p>
          </div>
          
          <div className="grid md:grid-cols-2 lg:grid-cols-4 gap-8">
            {features.map((feature, index) => (
              <div key={index} className="card-hover text-center">
                <div className="w-16 h-16 bg-primary-100 rounded-full flex items-center justify-center mx-auto mb-4">
                  <feature.icon className="w-8 h-8 text-primary-600" />
                </div>
                <h3 className="text-xl font-semibold text-slate-900 mb-2">
                  {feature.title}
                </h3>
                <p className="text-slate-600">
                  {feature.description}
                </p>
              </div>
            ))}
          </div>
        </div>
      </section>

      {/* Use Cases Section */}
      <section className="py-20 bg-slate-50">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-16">
            <h2 className="text-3xl md:text-4xl font-bold text-slate-900 mb-4">
              Universal Platform Benefits
            </h2>
            <p className="text-xl text-slate-600 max-w-3xl mx-auto">
              One codebase, multiple industries. Shared infrastructure costs and cross-domain 
              knowledge transfer for maximum scalability.
            </p>
          </div>
          
          <div className="grid md:grid-cols-2 lg:grid-cols-4 gap-8">
            {useCases.map((useCase, index) => (
              <div key={index} className="card-hover">
                <div className={`w-12 h-12 ${useCase.color} rounded-lg flex items-center justify-center mb-4`}>
                  <useCase.icon className="w-6 h-6 text-white" />
                </div>
                <h3 className="text-xl font-semibold text-slate-900 mb-2">
                  {useCase.title}
                </h3>
                <p className="text-slate-600">
                  {useCase.description}
                </p>
              </div>
            ))}
          </div>
        </div>
      </section>

      {/* Benefits Section */}
      <section className="py-20 bg-white">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="grid lg:grid-cols-2 gap-12 items-center">
            <div>
              <h2 className="text-3xl md:text-4xl font-bold text-slate-900 mb-6">
                Key Success Factors
              </h2>
              <p className="text-xl text-slate-600 mb-8">
                Our platform combines technical excellence with business strategy to deliver 
                unmatched value across multiple industries.
              </p>
              <div className="space-y-4">
                {benefits.map((benefit, index) => (
                  <div key={index} className="flex items-center">
                    <CheckCircleIcon className="w-6 h-6 text-success-500 mr-3 flex-shrink-0" />
                    <span className="text-slate-700">{benefit}</span>
                  </div>
                ))}
              </div>
            </div>
            <div className="card bg-gradient-to-br from-primary-50 to-secondary-50">
              <h3 className="text-2xl font-bold text-slate-900 mb-4">
                Revenue Potential
              </h3>
              <div className="space-y-4">
                <div className="flex justify-between items-center">
                  <span className="text-slate-600">SaaS Subscriptions</span>
                  <span className="font-semibold text-slate-900">$99-$2,999/month</span>
                </div>
                <div className="flex justify-between items-center">
                  <span className="text-slate-600">Transaction Fees</span>
                  <span className="font-semibold text-slate-900">$0.01-$5.00</span>
                </div>
                <div className="flex justify-between items-center">
                  <span className="text-slate-600">API Licensing</span>
                  <span className="font-semibold text-slate-900">$0.005-$0.10/call</span>
                </div>
                <div className="flex justify-between items-center">
                  <span className="text-slate-600">Government Contracts</span>
                  <span className="font-semibold text-slate-900">$1M-$50M</span>
                </div>
                <div className="pt-4 border-t border-slate-200">
                  <div className="flex justify-between items-center">
                    <span className="text-lg font-semibold text-slate-900">Year 3 Revenue</span>
                    <span className="text-lg font-bold text-primary-600">$50M-$100M</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* CTA Section */}
      <section className="py-20 bg-gradient-to-r from-primary-600 to-secondary-600 text-white">
        <div className="max-w-4xl mx-auto text-center px-4 sm:px-6 lg:px-8">
          <h2 className="text-3xl md:text-4xl font-bold mb-6">
            Ready to Build the Future?
          </h2>
          <p className="text-xl text-primary-100 mb-8">
            Join us in creating the most comprehensive decentralized knowledge verification 
            platform that will revolutionize how we trust and verify information.
          </p>
          <div className="flex flex-col sm:flex-row gap-4 justify-center">
            <Link href="/register" className="bg-white text-primary-600 hover:bg-slate-100 font-medium py-3 px-8 rounded-lg transition-colors duration-200">
              Start Building
            </Link>
            <Link href="/contact" className="border-2 border-white text-white hover:bg-white hover:text-primary-600 font-medium py-3 px-8 rounded-lg transition-colors duration-200">
              Contact Us
            </Link>
          </div>
        </div>
      </section>
    </div>
  )
}
