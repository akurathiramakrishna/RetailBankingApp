package com.rk.retailbankingapp.feature.main.home.data.remote

import com.google.gson.JsonArray
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import java.io.IOException

class CustomerApiTest {

    private lateinit var server: MockWebServer
    private lateinit var api: CustomerApi

    @Before
    fun setUp(){
        server = MockWebServer()
        server.start()

        api = Retrofit.Builder()
            .baseUrl(server.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CustomerApi::class.java)
    }

    @After
    fun tearDown(){
        server.shutdown()
    }

    @Test
    fun `sends GET to users`() = runTest {
        server.enqueue(MockResponse().setBody("[]"))

        api.getCustomers()

        val request = server.takeRequest()
        assertEquals("GET", request.method)
        assertEquals("/users", request.path)
    }

    @Test
    fun `parses customer response from the API response`()=runTest {
        server.enqueue(MockResponse().setBody(USERS_JSON))

        val customers = api.getCustomers()
        assertEquals(1, customers.size)
        with(customers.first()){
            assertEquals(1,id)
            assertEquals("Leanne Graham",name)
            assertEquals("Bret",username)
            assertEquals("Sincere@april.biz",email)
        }
    }

    @Test
    fun `server error throws HttpException`() = runTest {
        server.enqueue(MockResponse().setResponseCode((500)))
        val error = runCatching { api.getCustomers() }
        assertTrue(error.exceptionOrNull() is HttpException)
    }

    @Test
    fun `connection disconnected throws exception`()= runTest {
        server.shutdown()
        val error = runCatching { api.getCustomers() }
        assertTrue(error.exceptionOrNull() is IOException)
    }

    private companion object{
        const val USERS_JSON = """
            [
            {
                "id": 1,
                "name": "Leanne Graham",
                "username": "Bret",
                "email": "Sincere@april.biz",
                "address": {
                "street": "Kulas Light",
                "suite": "Apt. 556",
                "city": "Gwenborough",
                "zipcode": "92998-3874",
                "geo": {
                "lat": "-37.3159",
                "lng": "81.1496"
            }
            },
                "phone": "1-770-736-8031 x56442",
                "website": "hildegard.org",
                "company": {
                "name": "Romaguera-Crona",
                "catchPhrase": "Multi-layered client-server neural-net",
                "bs": "harness real-time e-markets"
            }
            }]
        """
    }

}