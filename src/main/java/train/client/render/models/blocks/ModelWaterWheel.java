package train.client.render.models.blocks;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import ebf.tim.utility.CommonUtil;
import fexcraft.tmt.slim.ModelBase;
import fexcraft.tmt.slim.ModelRendererTurbo;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.util.ForgeDirection;
import org.lwjgl.opengl.GL11;
import train.common.library.Info;
import train.common.tile.TileWaterWheel;

@SideOnly(Side.CLIENT)
public class ModelWaterWheel extends ModelBase {
	private ModelRendererTurbo modelWaterWheel;
	private long lastframe;
	private float wheel;
	public float wheel1 = 0.4188790204786391F;

	public ModelWaterWheel() {
		modelWaterWheel = new ModelRendererTurbo(this);
		modelWaterWheel.addObj(Info.modelPrefix + "water_wheel.obj");
	}

	public void render() {
		GL11.glPushMatrix();
		modelWaterWheel.render(1);
		GL11.glPopMatrix();
	}

	public void render(TileWaterWheel waterWheel, double x, double y, double z) {
		// Push a blank matrix onto the stack
		GL11.glPushMatrix();

		// Move the object into the correct position on the block (because the OBJ's origin is the center of the object)
		GL11.glTranslatef((float) x + 0.5f, (float) y + 0.5f, (float) z + 0.5f);

		// Bind the texture, so that OpenGL properly textures our block.
		fexcraft.tmt.slim.Tessellator.bindTexture(new ResourceLocation(Info.resourceLocation,Info.modelTexPrefix + "water_wheel_uv.png"));
		int j = 0x331D14;//0x1C0F0A; //0x5a3222;
		//System.out.println(j);
		float f1 = 1.0F;
		float f2 = (float) (j >> 16 & 255) / 255.0F;
		float f3 = (float) (j >> 8 & 255) / 255.0F;
		float f4 = (float) (j & 255) / 255.0F;
		GL11.glColor4f(f1 * f2, f1 * f3, f1 * f4, 1);
		// Lay the wheel vertical: the OBJ parser swaps axes so the flat wheel loads with its
		// face in the X-Z plane; a Z-rotation stands it up (face in Y-Z, axle along X).
		GL11.glRotatef(90,0,0,1);
		// Uniform scale so the ~5.9-unit model fits the 1-block space. The old per-facing
		// non-uniform scales squashed the wheel into a distorted disc (wrong size/sideways).
		GL11.glScalef(0.15f, 0.15f, 0.15f);
		// Spin around the axle (X) before the facing rotations so the wheel spins in place for
		// every facing; spinning around Z only worked for east/west and tumbled for north/south.
		if (waterWheel.getFacing()!= ForgeDirection.UNKNOWN) {
			long now = System.nanoTime();
			int elapsed = (int) ((now - lastframe) / (1000 * 100));
			wheel -= (float) elapsed / 300.0f;
			lastframe = now;
			GL11.glRotatef(-(wheel + wheel1), 1F, 0F, 0F);
		}
		int facing = CommonUtil.getBlockFacing(waterWheel.getWorldObj(), (int) waterWheel.xCoord, (int) waterWheel.yCoord, (int) waterWheel.zCoord);
		if (facing == 3) {
			GL11.glRotatef(90, 0, 1, 0);
		}
		if (facing == 1) {
			GL11.glRotatef(-90, 0, 1, 0);
		}
		if (facing == 2) {
			GL11.glRotatef(180, 0, 1, 0);
		}
		this.render();
		//GL11.glColor3f(1, 1, 1);

		// Pop this matrix from the stack.
		GL11.glPopMatrix();
	}
}