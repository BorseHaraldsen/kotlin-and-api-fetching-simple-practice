import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.example.UserFetcher
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class UserFetcherTest {

    @Test
    fun `fetch users returns expected result`() {
        val server = MockWebServer()
        server.enqueue(
                MockResponse()
                        .setBody("""[{
  "id": 1,
  "name": "Alice",
  "username": "alice",
  "email": "a@example.com",
  "address": {
    "street": "Main St",
    "suite": "Apt. 1",
    "city": "Testville",
    "zipcode": "12345",
    "geo": { "lat": "0", "lng": "0" }
  },
  "phone": "123456",
  "website": "example.com",
  "company": { "name": "TestCo", "catchPhrase": "Testing!", "bs": "test-things" }
}]""")
                        .setHeader("Content-Type", "application/json")
        )
        server.start()

        val fetcher = UserFetcher(OkHttpClient())
        val users: List<User> = fetcher.fetchUsers(server.url("/").toString())

        assertEquals(1, users.size)
        assertEquals("Alice", users[0].name)

        server.shutdown()
    }
}
