package ru.yeahub.network_impl

import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import com.google.gson.JsonParseException
import ru.yeahub.network_api.models.GetActiveQuizzesResponse
import java.lang.reflect.Type

internal class ActiveQuizzesDeserializer : JsonDeserializer<GetActiveQuizzesResponse> {

    override fun deserialize(
        json: JsonElement,
        typeOfT: Type,
        context: JsonDeserializationContext,
    ): GetActiveQuizzesResponse {
        val data = json.asJsonObject.getAsJsonArray("data") ?: throw JsonParseException("Missing quizzes")
        // Swagger описывает вложенные массивы. Поддерживаем и обычную страницу с плоским списком.
        val quizzes = data.flatMap { item ->
            if (item.isJsonArray) item.asJsonArray.toList() else listOf(item)
        }.map { item ->
            context.deserialize<GetActiveQuizzesResponse.Quiz>(item, GetActiveQuizzesResponse.Quiz::class.java)
        }

        return GetActiveQuizzesResponse(quizzes)
    }
}
