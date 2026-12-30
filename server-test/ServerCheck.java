package probe;
import net.fabricmc.api.DedicatedServerModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.server.network.*;
import net.minecraft.network.*;
import net.minecraft.util.Hand;
import net.minecraft.item.*;
import java.util.UUID;
import com.mojang.authlib.GameProfile;
import com.mod.registry.*;
import com.mod.entity.*;
import net.minecraft.util.math.*;
import net.minecraft.component.*;
import net.minecraft.component.type.PotionContentsComponent;
public class ServerCheck implements DedicatedServerModInitializer {
 static void check(boolean pass,String name){if(!pass)throw new AssertionError(name);}
 public void onInitializeServer(){
  ServerLifecycleEvents.SERVER_STARTED.register(server->{
   var world=server.getOverworld();
   var profile=new GameProfile(UUID.randomUUID(),"FireflyProbe");
   var player=new ServerPlayerEntity(server,world,profile,net.minecraft.network.packet.c2s.common.SyncedClientOptions.createDefault());
   new ServerPlayNetworkHandler(server,new ClientConnection(NetworkSide.SERVERBOUND),player,ConnectedClientData.createDefault(profile,false));
   world.onPlayerConnected(player);
   player.setPosition(0,100,0);
   var f=EntityRegister.FIREFLY.create(world);
   f.setPosition(1,100,0);f.setSilent(true);f.setCustomName(net.minecraft.text.Text.literal("Spark"));
   world.spawnEntity(f);
   check(net.minecraft.entity.passive.FrogEntity.isValidFrogFood(f),"frog");
   player.setStackInHand(Hand.MAIN_HAND,new ItemStack(Items.GLASS_BOTTLE));
   f.interact(player,Hand.MAIN_HAND);
   var bottle=player.getStackInHand(Hand.MAIN_HAND);
   check(bottle.isOf(ItemRegister.FIREFLY_BOTTLE)&&f.isRemoved(),"capture");
   ((com.mod.item.EntityBottleItem)bottle.getItem()).onEmptied(player,world,bottle,new BlockPos(2,100,0));
   var released=world.getEntitiesByClass(FireflyEntity.class,new Box(-5,95,-5,5,105,5),e->e.isAlive()).getFirst();
   check(released.isSilent()&&released.isFromBottle()&&released.getName().getString().equals("Spark"),"release");
   var tag=new net.minecraft.nbt.NbtCompound();
   released.writeCustomDataToNbt(tag);
   var copy=EntityRegister.FIREFLY.create(world);
   for(int[] pair:new int[][]{{0,0},{2,1},{7,2},{30,3}}){
     tag.putInt("Illuminant",pair[0]);copy.readCustomDataFromNbt(tag);
     check(copy.getLuminance()==pair[1] && copy.isFromBottle(),"glow and persistence");
   }
   tag.putBoolean("FromBottle",false);copy.readCustomDataFromNbt(tag);check(!copy.isFromBottle(),"wild");
   for(String id:new String[]{"photocyte_from_smelting_firefly_bottle","glow_powder"})check(server.getRecipeManager().get(net.minecraft.util.Identifier.of("anxff",id)).isPresent(),id);
   var brew=server.getBrewingRecipeRegistry();
   var awkward=PotionContentsComponent.createStack(Items.POTION,net.minecraft.potion.Potions.AWKWARD);
   var glow=brew.craft(new ItemStack(ItemRegister.GLOW_POWDER),awkward);
   check(glow.get(DataComponentTypes.POTION_CONTENTS).matches(PotionRegister.GLOW_POTION),"brew");
   var extended=brew.craft(new ItemStack(Items.REDSTONE),glow);
   check(extended.get(DataComponentTypes.POTION_CONTENTS).matches(PotionRegister.LONG_GLOW_POTION),"extend");
   System.out.println("PASS frog food, capture, release with name and silent flag, recipes, brewing and redstone");
  });
 }
}
