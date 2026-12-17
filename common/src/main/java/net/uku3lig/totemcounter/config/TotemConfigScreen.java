package net.uku3lig.totemcounter.config;

import net.minecraft.client.gui.components.tabs.MenuTabBar;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.uku3lig.totemcounter.TotemCounter;
import net.uku3lig.ukulib.config.option.CyclingOption;
import net.uku3lig.ukulib.config.option.ScreenOpenButton;
import net.uku3lig.ukulib.config.option.SimpleButton;
import net.uku3lig.ukulib.config.option.WidgetCreator;
import net.uku3lig.ukulib.config.option.widget.ButtonTab;
import net.uku3lig.ukulib.config.screen.TabbedConfigScreen;

public class TotemConfigScreen extends TabbedConfigScreen<TotemCounterConfig> {
    public TotemConfigScreen(Screen parent) {
        super("totemcounter.config", parent, TotemCounter.getManager());
    }

    @Override
    protected void addTabs(MenuTabBar.Builder builder, TotemCounterConfig config) {
        builder.addTab(Component.translatable("totemcounter.config.pop"), new PopCounterTab());
        builder.addTab(Component.translatable("totemcounter.config.display"), new TotemDisplayTab());
    }

    public class PopCounterTab extends ButtonTab<TotemCounterConfig> {
        public PopCounterTab() {
            super(TotemConfigScreen.this.manager);
        }

        @Override
        public WidgetCreator[] getWidgets(TotemCounterConfig config) {
            return new WidgetCreator[]{
                    CyclingOption.ofBoolean("totemcounter.config.enabled", config.isCounterEnabled(), config::setCounterEnabled),
                    CyclingOption.ofBoolean("totemcounter.config.pop.separator", config.isSeparator(), config::setSeparator),
                    CyclingOption.ofBoolean("totemcounter.config.colors", config.isCounterColors(), config::setCounterColors),
                    CyclingOption.ofBoolean("totemcounter.config.tab", config.isShowInTab(), config::setShowInTab),
                    new SimpleButton("totemcounter.reset", b -> TotemCounter.resetPopCounter())
            };
        }
    }

    public class TotemDisplayTab extends ButtonTab<TotemCounterConfig> {
        public TotemDisplayTab() {
            super(TotemConfigScreen.this.manager);
        }

        @Override
        public WidgetCreator[] getWidgets(TotemCounterConfig config) {
            return new WidgetCreator[]{
                    CyclingOption.ofBoolean("totemcounter.config.enabled", config.isDisplayEnabled(), config::setDisplayEnabled),
                    new ScreenOpenButton("ukulib.position", parent -> new DisplayPositionSelectScreen(parent, config)),
                    CyclingOption.ofBoolean("totemcounter.config.display.defaultTotem", config.isUseDefaultTotem(), config::setUseDefaultTotem),
                    CyclingOption.ofBoolean("totemcounter.config.colors", config.isDisplayColors(), config::setDisplayColors),
                    CyclingOption.ofBoolean("totemcounter.config.display.coloredXpBar", config.isColoredXpBar(), config::setColoredXpBar),
                    CyclingOption.ofBoolean("totemcounter.config.display.alwaysShowBar", config.isAlwaysShowBar(), config::setAlwaysShowBar),
                    CyclingOption.ofBoolean("totemcounter.config.display.showPopCounter", config.isShowPopCounter(), config::setShowPopCounter)
            };
        }
    }
}
