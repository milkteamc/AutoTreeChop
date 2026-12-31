/*
 * Copyright (C) 2026 MilkTeaMC and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */
 
package org.milkteamc.autotreechop.updater;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import org.bukkit.plugin.PluginDescriptionFile;
import org.junit.jupiter.api.Test;
import org.milkteamc.autotreechop.AutoTreeChop;

class ModrinthUpdateCheckerTest {

    @Test
    void ignoresResultsFromChecksStartedBeforeDisable() throws Exception {
        AutoTreeChop plugin = mock(AutoTreeChop.class);
        Server server = mock(Server.class);
        PluginDescriptionFile description = mock(PluginDescriptionFile.class);
        when(description.getVersion()).thenReturn("1.0.0");
        when(plugin.getPluginDescription()).thenReturn(description);
        when(plugin.getServer()).thenReturn(server);
        when(server.getBukkitVersion()).thenReturn("1.20.4-R0.1-SNAPSHOT");

        ModrinthUpdateChecker checker = new ModrinthUpdateChecker(plugin, "autotreechop", "paper");
        Method publishResult = ModrinthUpdateChecker.class.getDeclaredMethod("publishResult", long.class, String.class);
        Method isCurrentCheck = ModrinthUpdateChecker.class.getDeclaredMethod("isCurrentCheck", long.class);
        publishResult.setAccessible(true);
        isCurrentCheck.setAccessible(true);

        long stale = generation(checker).incrementAndGet();
        checker.setEnabled(false);

        assertFalse((Boolean) isCurrentCheck.invoke(checker, stale));
        assertFalse((Boolean) publishResult.invoke(checker, stale, "1.0.1"));
        assertFalse(checker.shouldNotifyPlayer(mock(Player.class)));
    }

    private static AtomicLong generation(ModrinthUpdateChecker checker) throws Exception {
        var field = ModrinthUpdateChecker.class.getDeclaredField("checkGeneration");
        field.setAccessible(true);
        return (AtomicLong) field.get(checker);
    }
}
