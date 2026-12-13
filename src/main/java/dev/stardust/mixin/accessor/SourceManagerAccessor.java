package dev.stardust.mixin.accessor;

import net.minecraft.client.sound.Source;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.client.sound.Channel;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Channel.SourceManager.class)
public interface SourceManagerAccessor {
    @Accessor("source")
    
    Source getSource();
}
