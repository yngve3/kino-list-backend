package com.kinolist.api

import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import io.ktor.server.testing.testApplication
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ApiApplicationTest {

    @Test
    fun `health endpoint returns ok`() = testApplication {
        application {
            module()
        }

        assertEquals(HttpStatusCode.OK, client.get("/health").status)
    }

    @Test
    fun `docs endpoint returns swagger ui`() = testApplication {
        application {
            module()
        }

        val response = client.get("/docs")

        assertEquals(HttpStatusCode.OK, response.status)
        assertTrue(response.bodyAsText().contains("Swagger UI"))
    }

    @Test
    fun `docs endpoint serves openapi specification`() = testApplication {
        application {
            module()
        }

        val response = client.get("/docs/documentation.yaml")

        assertEquals(HttpStatusCode.OK, response.status)
        assertTrue(response.bodyAsText().contains("title: Kinolist API"))
    }
}
