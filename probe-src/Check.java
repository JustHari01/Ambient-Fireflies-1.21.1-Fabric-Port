package probe;
import com.mod.render.entity.model.FireflyEntityModel;
public class Check implements net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint {
 public void onPreLaunch(){try{
 net.minecraft.SharedConstants.createGameVersion();net.minecraft.Bootstrap.initialize();
 var model=new FireflyEntityModel(FireflyEntityModel.getTexturedModelData().createModel());
 if(model.getPart().getChild("bone").isEmpty())throw new AssertionError();
 for(String s:new String[]{"com.mod.render.entity.FireflyEntityRenderer","com.mod.particle.FireflyParticle","com.mod.AmbientFirefliesClient"})Class.forName(s,false,getClass().getClassLoader());
 System.out.println("PASS firefly model bake, bone, renderer and particle class loading");
 Runtime.getRuntime().halt(0);
 }catch(Throwable e){e.printStackTrace();Runtime.getRuntime().halt(3);}}
}
