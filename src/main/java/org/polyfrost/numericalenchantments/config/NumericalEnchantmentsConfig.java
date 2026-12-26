package org.polyfrost.numericalenchantments.config;

import org.polyfrost.numericalenchantments.NumericalEnchantments;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

public class NumericalEnchantmentsConfig extends Config {
    public NumericalEnchantmentsConfig() {
        super(NumericalEnchantments.ID + ".json", NumericalEnchantments.NAME, Category.QOL);

        loadFrom("patcher.toml");
    }

    @Switch(
        title = "numericalenchantments.config.numerical-enchants",
        description = "numericalenchantments.config.numerical-enchants.description"
    )
    public boolean numericalEnchants;

    @Switch(
        title = "numericalenchantments.config.better-roman-numerals",
        description = "numericalenchantments.config.better-roman-numerals.description"
    )
    public boolean betterRomanNumerals = true;
}
