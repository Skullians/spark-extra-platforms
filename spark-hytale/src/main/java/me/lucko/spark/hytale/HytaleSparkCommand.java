/*
 * This file is part of spark.
 *
 *  Copyright (c) lucko (Luck) <luck@lucko.me>
 *  Copyright (c) contributors
 *
 *  This program is free software: you can redistribute it and/or modify
 *  it under the terms of the GNU General Public License as published by
 *  the Free Software Foundation, either version 3 of the License, or
 *  (at your option) any later version.
 *
 *  This program is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  GNU General Public License for more details.
 *
 *  You should have received a copy of the GNU General Public License
 *  along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */

package me.lucko.spark.hytale;

import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import me.lucko.spark.common.SparkPlatform;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

public class HytaleSparkCommand extends AbstractCommand {
    private final SparkPlatform platform;

    public HytaleSparkCommand(SparkPlatform platform) {
        super("spark", "Spark command");
        setAllowsExtraArguments(true);
        // TODO: better way to use arguments?
        this.platform = platform;
    }

    @Override
    protected @Nullable CompletableFuture<Void> execute(@NonNull CommandContext ctx) {
        String[] args = ctx.getInputString().split(" ");
        return this.platform.executeCommand(HytaleCommandSender.of(ctx.sender()), Arrays.copyOfRange(args, 1, args.length));
    }

}
