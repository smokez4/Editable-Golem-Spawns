package smokez4;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.Toml4jConfigSerializer;
import net.fabricmc.api.ModInitializer;

public class EditableGolemSpawns implements ModInitializer {
    public static GolemSpawnsConfig config;
    @Override
    public void onInitialize() {
        AutoConfig.register(GolemSpawnsConfig.class, Toml4jConfigSerializer::new);
        config = AutoConfig.getConfigHolder(GolemSpawnsConfig.class).getConfig();
    }
}