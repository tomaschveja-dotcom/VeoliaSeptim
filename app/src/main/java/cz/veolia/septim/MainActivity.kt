package cz.veolia.septim

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.browser.customtabs.CustomTabsIntent
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private val septimUrl = "https://veolia.septim.cz"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        authenticateBeforeOpening()
    }

    private fun authenticateBeforeOpening() {
        val authenticators =
            BiometricManager.Authenticators.BIOMETRIC_STRONG or
            BiometricManager.Authenticators.BIOMETRIC_WEAK

        val biometricManager = BiometricManager.from(this)
        when (biometricManager.canAuthenticate(authenticators)) {
            BiometricManager.BIOMETRIC_SUCCESS -> showBiometricPrompt()
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> {
                Toast.makeText(
                    this,
                    "V telefonu není nastavena biometrie. Nejprve ji nastavte v systému Android.",
                    Toast.LENGTH_LONG
                ).show()
                finish()
            }
            else -> {
                Toast.makeText(
                    this,
                    "Toto zařízení nemá dostupnou podporovanou biometrii.",
                    Toast.LENGTH_LONG
                ).show()
                finish()
            }
        }
    }

    private fun showBiometricPrompt() {
        val executor = ContextCompat.getMainExecutor(this)
        val prompt = BiometricPrompt(
            this,
            executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(
                    result: BiometricPrompt.AuthenticationResult
                ) {
                    super.onAuthenticationSucceeded(result)
                    openSeptim()
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    super.onAuthenticationError(errorCode, errString)
                    finish()
                }

                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                }
            }
        )

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Veolia Septim")
            .setSubtitle("Ověřte svou totožnost pro otevření aplikace")
            .setAllowedAuthenticators(
                BiometricManager.Authenticators.BIOMETRIC_STRONG or
                    BiometricManager.Authenticators.BIOMETRIC_WEAK
            )
            .setNegativeButtonText("Zrušit")
            .build()

        prompt.authenticate(promptInfo)
    }

    private fun openSeptim() {
        try {
            val customTabsIntent = CustomTabsIntent.Builder()
                .setShowTitle(false)
                .build()
            customTabsIntent.launchUrl(this, Uri.parse(septimUrl))
        } catch (_: Exception) {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(septimUrl))
            startActivity(intent)
        }
        finish()
    }
}
