import { api } from '../lib/api'
import { useAuth } from '../hooks/useAuth'
import type { Tweet } from '../pages/Dashboard'

function formatTime(iso: string) {
  try {
    const d = new Date(iso)
    const now = new Date()
    const diffMs = now.getTime() - d.getTime()
    const diffMins = Math.floor(diffMs / 60000)
    const diffHours = Math.floor(diffMs / 3600000)
    const diffDays = Math.floor(diffMs / 86400000)
    if (diffMins < 1) return 'Now'
    if (diffMins < 60) return `${diffMins}m`
    if (diffHours < 24) return `${diffHours}h`
    if (diffDays < 7) return `${diffDays}d`
    return d.toLocaleDateString()
  } catch {
    return ''
  }
}

export default function TweetList({
  tweets,
  currentUserId,
  onDelete,
}: {
  tweets: Tweet[]
  currentUserId?: number
  onDelete: (id: number) => void
}) {
  const { user } = useAuth()

  const handleDelete = async (id: number) => {
    if (!confirm('Delete this tweet?')) return
    try {
      await api.delete(`/api/tweets/${id}`, {
        headers: user?.id ? { 'X-User-Id': String(user.id) } : {},
      })
      onDelete(id)
    } catch {
      // ignore
    }
  }

  if (tweets.length === 0) {
    return (
      <div style={{ padding: '3rem 1.25rem', textAlign: 'center', color: 'var(--text-muted)' }}>
        <p style={{ fontSize: '17px', marginBottom: '0.5rem' }}>No tweets yet</p>
        <p style={{ fontSize: '15px' }}>Post one above to get started.</p>
      </div>
    )
  }

  return (
    <>
      {tweets.map((t) => {
        const initial = '?'
        const isOwner = currentUserId === t.userId
        return (
          <article key={t.id} className="tweet-card">
            <div className="tweet-avatar" aria-hidden>
              {initial}
            </div>
            <div className="tweet-body">
              <div className="tweet-header-row">
                <span className="tweet-display-name">You</span>
                <span className="tweet-meta">·</span>
                <span className="tweet-meta">{formatTime(t.createdAt)}</span>
              </div>
              <div className="tweet-content">{t.content}</div>
              <div className="tweet-actions">
                <button type="button" className="tweet-action-btn" aria-label="Reply" disabled>
                  💬 Reply
                </button>
                <button type="button" className="tweet-action-btn" aria-label="Retweet" disabled>
                  🔁 Retweet
                </button>
                <button type="button" className="tweet-action-btn" aria-label="Like" disabled>
                  ♡ Like
                </button>
                {isOwner && (
                  <button
                    type="button"
                    className="tweet-action-btn danger"
                    aria-label="Delete"
                    onClick={() => handleDelete(t.id)}
                  >
                    🗑 Delete
                  </button>
                )}
              </div>
            </div>
          </article>
        )
      })}
    </>
  )
}
