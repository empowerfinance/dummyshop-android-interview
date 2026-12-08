package com.example.interviewdummyshop.core.analytics.experiments

/**
 * The registry of feature gate keys (`KEY_FG_*`) and experiment keys (`KEY_EXP_*`).
 * Add new keys here, with the same key string iOS uses.
 */
object ExperimentConfig {

    enum class Variant(val variantName: String) {
        /** Not in the experiment, or the value could not be read. Treat as control. */
        EXCLUDED("excluded"),
        CONTROL("control"),
        VARIANT_A("variant_a"),
        VARIANT_B("variant_b");

        companion object {
            fun fromString(value: String): Variant =
                entries.firstOrNull { it.variantName.equals(value, ignoreCase = true) } ?: EXCLUDED
        }
    }

    /** Reads an experiment's variant and records the exposure. See [RemoteValueProvider]. */
    suspend fun RemoteValueProvider.getExperimentVariant(experimentKey: String): Variant =
        Variant.fromString(getString(experimentKey, Variant.EXCLUDED.variantName))

    //region Feature gates
    /** Shows the order total at the bottom of the cart. */
    const val KEY_FG_CART_SHOW_TOTAL = "mobile.cart-show-total"
    //endregion

    //region Experiments
    //endregion
}
