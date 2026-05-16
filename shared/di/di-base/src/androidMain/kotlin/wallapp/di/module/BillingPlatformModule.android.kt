package wallapp.di.module

import org.koin.core.module.Module
import org.koin.dsl.module
import wallapp.billing.verifier.BillingVerifier
import wallapp.billing.verifier.BillingVerifierDebug
import wallapp.di.NamedScope
import wallapp.entitlement.EntitlementSkuSpecsGooglePlay


@Suppress("RemoveExplicitTypeArguments")
val BillingPlatformModule: Module = module {
    single<BillingVerifier> { BillingVerifierDebug() }
    single<EntitlementSkuSpecsGooglePlay> { EntitlementSkuSpecsGooglePlay(get()) }

}