/*
 * This file is part of Algrim Chat, a chat styling fabric mod.
 * Copyright (C) 2023-2026.
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License
 * version 3 as published by the Free Software Foundation.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package mc.algrim.fabric.chat.mixin;

import mc.algrim.fabric.chat.AlgrimChat;
import mc.algrim.fabric.chat.ChatProcessor;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChatComponent.class)
public class ChatHudMixin {

    @ModifyVariable(
        method = "addMessage",
        at = @At("HEAD"),
        argsOnly = true,
        name = "contents")
    private Component onClientChat(Component contents) {
        try {
            return ChatProcessor.INSTANCE.execute(contents);
        } catch (Exception e) {
            AlgrimChat.getLogger().error("There was an error applying style", e);
            return contents;
        }
    }
}
