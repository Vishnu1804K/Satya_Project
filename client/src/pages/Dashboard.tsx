import { useState, useEffect } from 'react'
import { useAuth } from '../hooks/useAuth'
import { api } from '../lib/api'
import TweetComposer from '../components/TweetComposer'
import TweetList from '../components/TweetList'

export interface Tweet {
  id: number
  userId: number
  content: string
  mediaUrls?: string
  createdAt: string
  updatedAt?: string
}

export default function Dashboard() {
  const { user } = useAuth()
  const [tweets, setTweets] = useState<Tweet[]>([])
  const [loading, setLoading] = useState(true)

  const loadTweets = async () => {
    if (!user) return
    try {
      const res = await api.get<{ content: Tweet[] }>(`/api/tweets/user/${user.id}?size=50`)
      setTweets(res.data.content ?? [])
    } catch {
      setTweets([])
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    loadTweets()
  }, [user?.id])

  const onTweetCreated = () => {
    loadTweets()
  }

  const onTweetDeleted = (id: number) => {
    setTweets((prev) => prev.filter((t) => t.id !== id))
  }

  return (
    <>
      <header className="feed-header">
        <h2 className="feed-title">Home</h2>
      </header>
      <TweetComposer onSuccess={onTweetCreated} />
      {loading ? (
        <div style={{ padding: '2rem 1.25rem', color: 'var(--text-muted)' }}>
          Loading...
        </div>
      ) : (
        <TweetList tweets={tweets} currentUserId={user?.id} onDelete={onTweetDeleted} />
      )}
    </>
  )
}
