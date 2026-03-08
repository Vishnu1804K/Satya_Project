import { useState } from 'react'
import { api } from '../lib/api'
import { useAuth } from '../hooks/useAuth'

const MAX_LENGTH = 280

export default function TweetComposer({ onSuccess }: { onSuccess: () => void }) {
  const { user } = useAuth()
  const [content, setContent] = useState('')
  const [error, setError] = useState('')
  const [submitting, setSubmitting] = useState(false)

  const over = content.length > MAX_LENGTH
  const canSubmit = content.trim().length > 0 && !over && !submitting

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault()
    if (!canSubmit) return
    setError('')
    setSubmitting(true)
    try {
      await api.post('/api/tweets', { content: content.trim() }, {
        headers: user?.id ? { 'X-User-Id': String(user.id) } : {},
      })
      setContent('')
      onSuccess()
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to post tweet')
    } finally {
      setSubmitting(false)
    }
  }

  const initial = user?.firstName?.charAt(0)?.toUpperCase() || '?'

  return (
    <div className="tweet-composer-wrap">
      <form onSubmit={handleSubmit}>
        <div style={{ display: 'flex', gap: '0.75rem' }}>
          <div className="tweet-avatar" aria-hidden>
            {initial}
          </div>
          <div style={{ flex: 1, minWidth: 0 }}>
            <textarea
              placeholder="What's happening?"
              value={content}
              onChange={(e) => setContent(e.target.value)}
              maxLength={MAX_LENGTH + 50}
              rows={3}
              style={{
                width: '100%',
                minHeight: '80px',
                padding: '0.5rem 0',
                fontSize: '20px',
                fontFamily: 'inherit',
                border: 'none',
                outline: 'none',
                resize: 'none',
                background: 'transparent',
              }}
            />
            <div className="tweet-composer-actions">
              <span className={`tweet-char-count ${over ? 'over' : ''}`}>
                {content.length > 260 && (
                  <span style={over ? { color: 'var(--error)' } : undefined}>
                    {content.length} / {MAX_LENGTH}
                  </span>
                )}
              </span>
              <button type="submit" className="btn btn-twitter" disabled={!canSubmit}>
                Post
              </button>
            </div>
            {error && <div className="auth-error" style={{ marginTop: '0.5rem' }}>{error}</div>}
          </div>
        </div>
      </form>
    </div>
  )
}
