package net.farkas.slimebounce;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = SlimeBounce.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.BooleanValue ENABLE_SLIME_BOUNCING =
            BUILDER.push("Slime Bouncing")
                    .comment("Allow entities to bounce on slime entities like slime blocks.")
                    .define("enable_slime_bouncing", true);

    private static final ForgeConfigSpec.DoubleValue BOUNCE_FORCE_MULTIPLIER =
            BUILDER.comment("Bounce force multiplier for slime entity bouncing.")
                    .defineInRange("bounce_force_multiplier", 1D, 0f, Double.MAX_VALUE);

    private static final ForgeConfigSpec.DoubleValue MIN_BOUNCE_VELOCITY =
            BUILDER.comment("The minimum vertical velocity to allow bouncing off of a slime entity.")
                    .defineInRange("min_bounce_velocity", 0.3D, 0f, Double.MAX_VALUE);

    private static final ForgeConfigSpec.DoubleValue MAX_BOUNCE_VELOCITY =
            BUILDER.comment("The maximum vertical velocity after bouncing off of a slime entity. Set to 0 to remove max limit.")
                    .defineInRange("max_bounce_velocity", 0D, 0D, Double.MAX_VALUE);

    private static final ForgeConfigSpec.BooleanValue ENABLE_SLIME_SQUASHING =
            BUILDER.pop()
                    .push("Slime Squashing")
                    .comment("Allow the squashing apart of slime entities by bouncing on them multiple times.")
                    .define("enable_slime_squashing", true);

    private static final ForgeConfigSpec.IntValue BOUNCE_SQUASHING_COUNT_MULTIPLIER =
            BUILDER.comment("The multiplier that defines how much you need to bounce on a slime entity to squash it apart based on its size.")
                    .defineInRange("bounce_squashing_count_multiplier", 1, 1, Integer.MAX_VALUE);

    private static final ForgeConfigSpec.BooleanValue PREVENT_SLIME_ON_SLIME_SQUASHING =
            BUILDER.comment("Prevent slimes from squashing other slimes.")
                    .define("prevent_slime_on_slime_squashing", true);

    private static final ForgeConfigSpec.BooleanValue ENABLE_VELOCITY_BONUS_AFTER_SQUASH_KILLING_SLIME =
            BUILDER.comment("Enable the bouncer entity to get bonus velocity after killing a slime entity with squashing.")
                    .define("enable_velocity_bonus_after_squash_killing_slime", true);

    private static final ForgeConfigSpec.DoubleValue BONUS_SQUASH_KILL_VELOCITY_MULTIPLIER =
            BUILDER.comment("Set the multiplier that gets applied to the bouncer's velocity after killing a slime entity with squashing.")
                    .defineInRange("bonus_squash_kill_velocity_multiplier", 1.25D, 0f, Double.MAX_VALUE);


    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static boolean enableSlimeBouncing;
    public static double bounceForceMultiplier;
    public static double minBounceVelocity;
    public static double maxBounceVelocity;
    public static boolean enableSlimeSquashing;
    public static int bounceSquashingCountMultiplier;
    public static boolean preventSlimeOnSlimeSquashing;
    public static boolean enableVelocityBonusAfterSquashKillingSlime;
    public static double bonusSquashKillVelocityMultiplier;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        enableSlimeBouncing = ENABLE_SLIME_BOUNCING.get();
        bounceForceMultiplier = BOUNCE_FORCE_MULTIPLIER.get();
        minBounceVelocity = MIN_BOUNCE_VELOCITY.get();
        maxBounceVelocity = MAX_BOUNCE_VELOCITY.get();
        enableSlimeSquashing = ENABLE_SLIME_SQUASHING.get();
        bounceSquashingCountMultiplier = BOUNCE_SQUASHING_COUNT_MULTIPLIER.get();
        preventSlimeOnSlimeSquashing = PREVENT_SLIME_ON_SLIME_SQUASHING.get();
        enableVelocityBonusAfterSquashKillingSlime = ENABLE_VELOCITY_BONUS_AFTER_SQUASH_KILLING_SLIME.get();
        bonusSquashKillVelocityMultiplier = BONUS_SQUASH_KILL_VELOCITY_MULTIPLIER.get();
    }
}
