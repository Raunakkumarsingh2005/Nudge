import { useState, useEffect } from 'react'
import { Link2, MessageSquareText, Zap, Twitter, Linkedin, Mail, ArrowRight } from 'lucide-react'

function App() {
    const [scrolled, setScrolled] = useState(false)

    useEffect(() => {
        const handleScroll = () => setScrolled(window.scrollY > 40)
        window.addEventListener('scroll', handleScroll)
        return () => window.removeEventListener('scroll', handleScroll)
    }, [])

    // Scroll-reveal observer
    useEffect(() => {
        const observer = new IntersectionObserver(
            (entries) => {
                entries.forEach((entry) => {
                    if (entry.isIntersecting) {
                        entry.target.classList.add('visible')
                    }
                })
            },
            { threshold: 0.15, rootMargin: '0px 0px -40px 0px' }
        )

        document.querySelectorAll('.reveal').forEach((el) => observer.observe(el))
        return () => observer.disconnect()
    }, [])

    // Typewriter effect
    const [text, setText] = useState('')
    const [isDeleting, setIsDeleting] = useState(false)
    const [loopNum, setLoopNum] = useState(0)
    const [typingSpeed, setTypingSpeed] = useState(150)

    useEffect(() => {
        const words = ["intelligent.", "talking.", "searchable.", "actionable."]
        const i = loopNum % words.length
        const fullText = words[i]

        const handleTyping = () => {
            setText(isDeleting
                ? fullText.substring(0, text.length - 1)
                : fullText.substring(0, text.length + 1)
            )

            setTypingSpeed(isDeleting ? 30 : 150)

            if (!isDeleting && text === fullText) {
                setTimeout(() => setIsDeleting(true), 1500)
            } else if (isDeleting && text === '') {
                setIsDeleting(false)
                setLoopNum(loopNum + 1)
            }
        }

        const timer = setTimeout(handleTyping, typingSpeed)
        return () => clearTimeout(timer)
    }, [text, isDeleting, loopNum])

    return (
        <>
            {/* ===== GLOBAL FLOATING PARTICLES ===== */}
            <div className="particles-container">
                <div className="particle particle-1" />
                <div className="particle particle-2" />
                <div className="particle particle-3" />
                <div className="particle particle-4" />
                <div className="particle particle-5" />
                <div className="particle particle-6" />
                <div className="particle particle-7" />
                <div className="particle particle-8" />
                <div className="particle particle-9" />
                <div className="particle particle-10" />
                <div className="particle particle-11" />
                <div className="particle particle-12" />
            </div>

            {/* ===== NAVBAR ===== */}
            <nav className={`navbar ${scrolled ? 'scrolled' : ''}`}>
                <div className="container">
                    <a href="#" className="navbar-logo">
                        <span className="logo-dot" />
                        Nudge
                    </a>
                    <div className="navbar-links">
                        <a href="#features" onClick={(e) => { e.preventDefault(); document.getElementById('features')?.scrollIntoView({ behavior: 'smooth', block: 'center' }) }}>Features</a>
                        <a href="#how-it-works" onClick={(e) => { e.preventDefault(); document.getElementById('how-it-works')?.scrollIntoView({ behavior: 'smooth', block: 'center' }) }}>How It Works</a>
                    </div>
                </div>
            </nav>

            {/* ===== HERO ===== */}
            <section className="hero">
                <div className="hero-glow" />
                <div className="hero-glow-secondary" />
                <div className="hero-glow-tertiary" />
                <div className="hero-grid" />
                <div className="hero-ring" />
                <div className="hero-ring-inner" />


                <div className="hero-content">
                    <div className="hero-badge">
                        <span className="hero-badge-dot" />
                        Coming Soon
                    </div>

                    <h1>
                        Your meetings,
                        <br />
                        finally <span className="highlight">{text}</span><span className="cursor">|</span>
                    </h1>

                    <p className="hero-subtitle">
                        Nudge plugs into your meetings and remembers everything
                        so you don't have to. Ask it anything afterward.
                    </p>

                    {/* <a href="#" className="hero-cta-btn">
                        Coming Soon
                        <ArrowRight size={18} />
                    </a> */}
                </div>
            </section >

            {/* ===== FEATURES ===== */}
            < section className="features" id="features" >
                <div className="container">
                    <div className="features-header reveal">
                        <div className="section-label">
                            <span className="section-label-line" />
                            What Nudge Does
                            <span className="section-label-line" />
                        </div>
                        <h2 className="section-title">Less note-taking.<br />More doing.</h2>
                        <p className="section-subtitle">
                            Nudge sits in your meetings quietly, so you can actually pay attention to what's being said.
                        </p>
                    </div>

                    <div className="features-grid">
                        <div className="feature-card reveal reveal-delay-1">
                            <div className="feature-icon">
                                <Link2 size={24} />
                            </div>
                            <h3>Plug In Once</h3>
                            <p>
                                Connect your Zoom, Meet, or Teams. That's it.
                                Nudge handles the rest — no daily setup needed.
                            </p>
                        </div>

                        <div className="feature-card reveal reveal-delay-2">
                            <div className="feature-icon">
                                <MessageSquareText size={24} />
                            </div>
                            <h3>Talk to Your Meetings</h3>
                            <p>
                                "What did the client say about pricing?" Just ask.
                                Nudge pulls the answer straight from the transcript.
                            </p>
                        </div>

                        <div className="feature-card reveal reveal-delay-3">
                            <div className="feature-icon">
                                <Zap size={24} />
                            </div>
                            <h3>The TL;DR You Need</h3>
                            <p>
                                Summaries, decisions, and next steps — ready
                                before you've even left the call.
                            </p>
                        </div>
                    </div>
                </div>
            </section >

            {/* ===== HOW IT WORKS ===== */}
            < section className="how-it-works" id="how-it-works" >
                <div className="container">
                    <div className="how-it-works-header reveal">
                        <div className="section-label">
                            <span className="section-label-line" />
                            How It Works
                            <span className="section-label-line" />
                        </div>
                        <h2 className="section-title">Dead simple.<br />On purpose.</h2>
                    </div>

                    <div className="steps">
                        <div className="step reveal reveal-delay-1">
                            <div className="step-number">01</div>
                            <h3>Connect</h3>
                            <p>Link Zoom, Meet, or Teams. Takes about 10 seconds.</p>
                        </div>

                        <div className="step reveal reveal-delay-2">
                            <div className="step-number">02</div>
                            <h3>Forget About It</h3>
                            <p>Just have your meetings. Nudge listens and takes notes for you.</p>
                        </div>

                        <div className="step reveal reveal-delay-3">
                            <div className="step-number">03</div>
                            <h3>Ask Away</h3>
                            <p>Need something from the meeting? Just ask Nudge. It remembers everything.</p>
                        </div>
                    </div>
                </div>
            </section >

            {/* ===== CTA ===== */}
            < section className="cta-section" >
                <div className="container">
                    <div className="cta-box reveal">
                        <div className="cta-glow" />
                        <h2>We're building this<br />for people like you.</h2>
                        <p>
                            If you're tired of "I'll send the notes later" never
                            actually happening — Nudge is almost ready.
                        </p>
                        <a href="#" className="cta-btn">
                            Coming Soon
                            {/* <ArrowRight size={18} /> */}
                        </a>
                    </div>
                </div>
            </section >

            {/* ===== FOOTER ===== */}
            < footer className="footer" >
                <div className="container">
                    <div className="footer-logo">
                        <span className="logo-dot" />
                        Nudge
                    </div>
                    <span className="footer-copy">© 2026 Nudge. All rights reserved.</span>
                    <div className="footer-socials">
                        <a href="https://twitter.com/raunakkumar_27" target="_blank" rel="noopener noreferrer" className="footer-social-link" aria-label="Twitter / X">
                            <Twitter size={18} />
                        </a>
                        <a href="https://www.linkedin.com/in/raunak-kumar-singh-729343280" target="_blank" rel="noopener noreferrer" className="footer-social-link" aria-label="LinkedIn">
                            <Linkedin size={18} />
                        </a>
                        <a href="mailto:kumarsinghraunak27@gmail.com" className="footer-social-link" aria-label="Email">
                            <Mail size={18} />
                        </a>
                    </div>
                </div>
            </footer >
        </>
    )
}

export default App
