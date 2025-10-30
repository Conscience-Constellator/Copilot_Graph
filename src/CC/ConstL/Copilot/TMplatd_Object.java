package CC.ConstL.Copilot;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.ConstL.Typ;
import CC.Encycloped.Abs.Scal.Physc.Colr.Colr_Havr;

import java.awt.Color;

public interface TMplatd_Object<Typ_Typ extends Typ> extends Colr_Havr
{
	@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
	Typ_Typ Get_Typ();
		@Lin_DclAr @Neds_Ovrid(NEds=Yes) @Finishd(Is_Finishd=true)
		void Set_Typ(Object Typ_SOrc);
		@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default Color Get_Colr()
		{return Get_Typ().Get_Colr();}
		@Override @Neds_Ovrid(NEds=Nutrl) @Finishd(Is_Finishd=true)
		default void Set_Colr(Color Colr)
		{}
		default Object Get_ShAp()
		{return Get_Typ().Get_ShAp();}
}