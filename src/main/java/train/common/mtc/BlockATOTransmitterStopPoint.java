package train.common.mtc;



import dan200.computercraft.api.peripheral.IPeripheral;
import dan200.computercraft.api.peripheral.IPeripheralProvider;
import ebf.tim.utility.CommonUtil;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class BlockATOTransmitterStopPoint extends BlockContainer implements IPeripheralProvider {

   public static BlockATOTransmitterStopPoint instance;


   public BlockATOTransmitterStopPoint(Material p_i45386_1_) {
      super(p_i45386_1_);
      instance = this;


   }

   public IPeripheral getPeripheral(World world, int x, int y, int z, int side) {
      TileEntity tileEntity = CommonUtil.getTileEntity(world, x, y, z);
      // Only expose a peripheral when the tile entity actually implements IPeripheral;
      // casting blindly crashes when another mod's tile entity occupies the block.
      return tileEntity instanceof IPeripheral ? (IPeripheral)tileEntity : null;
   }



   @Override
   public TileEntity createNewTileEntity(World p_149915_1_, int p_149915_2_) {
      return new TileATOTransmitterStopPoint();
   }
}
