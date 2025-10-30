package Util;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Gom.ROt_Havr;

public interface PlAn_Or_Rol_ROtAtbl
		 extends 			 ROt_Havr
{
	@Lin_DclAr @Neds_Ovrid(NEds=Nutrl) @Finishd(Is_Finishd=true)
	default void PlAn_Or_Rol_ROt(double X,double Y,
								 boolean Is_Rol)
	{
		if(!Is_Rol)
		{
			RotAt(X,Y,0);
//			Get_ROt().Y=max(-PI/2,
//						min(+PI/2,ROt.Y));
		}
		else
		{
			RotAt(0,0,X);
		}
	}
			@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
			default void PlAn_Or_Rol_ROt(
				double Old_X,double Old_Y,
				double New_X,double New_Y,
				boolean Is_Rol)
			{
				PlAn_Or_Rol_ROt(
					New_X-Old_X,
					New_Y-Old_Y,
					Is_Rol);
			}
}