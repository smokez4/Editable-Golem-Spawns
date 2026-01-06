package smokez4;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;

@Config(name = "editablegolemspawns")
public
class GolemSpawnsConfig implements ConfigData {

    public long golemcooldowninticks = 600;
}
