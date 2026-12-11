package ru.yeahub.authentication.impl.forgotpassword.data.repository

import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import ru.yeahub.authentication.impl.forgotpassword.data.repository.remote.ForgotPasswordRemoteDataSourceApi
import ru.yeahub.authentication.impl.forgotpassword.domain.model.ForgotPasswordException
import ru.yeahub.authentication.impl.forgotpassword.domain.repository.ForgotPasswordRepositoryApi
import java.io.IOException

class ForgotPasswordRepositoryImpl(
    private val forgotPasswordApi: ForgotPasswordRemoteDataSourceApi
) : ForgotPasswordRepositoryApi {

    @Suppress("SwallowedException")
    override suspend fun resetPassword(email: String) {
        try {
            forgotPasswordApi.resetPassword(email)
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            throw ForgotPasswordException(
                type = ForgotPasswordException.Type.NETWORK,
                cause = e
            )
        } catch (e: HttpException) {
            throw ForgotPasswordException(
                type = ForgotPasswordException.Type.SERVER,
                httpCode = e.code(),
                cause = e
            )
        }
    }
}