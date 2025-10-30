package CC.ConstL.Copilot;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;

public interface ConstL_PArnt
		 extends RL_LOc_Havr, CC.ConstL.ConstL_PArnt<NOd>
{
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default void Mov_WO_Childrn(double X,double Y,double Z)
	{	SeprAt(this,Get_Childrn(),X,Y,Z);   }
}