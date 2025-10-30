package CC.ConstL.Copilot;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import static CC.Encycloped.Abs.Scal.Physc.Colr.Colr.Norml_Mixr;

import CC.ConstL.Conectn_Typ;
import CC.Encycloped.Abs.Scal.Physc.Colr.Colr_Havr.Colr_Havr_ConcrEt;

public class Ribon extends Colr_Havr_ConcrEt implements ConstL_Object<Conectn_Typ>
{
	@Override
	public Conectn_Typ Get_Typ()
	{
		return null;
	}
	@Override
	public void Set_Typ(Object Typ_SOrc)
	{
	}

	public Conectn A,B;
		public void Set(Conectn A,Conectn B)
		{
			this.A=A;
			this.B=B;
			UpdAt();
		}

	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	public void UpdAt()
	{Set_Colr(Norml_Mixr.Mix_Colr(A.Get_ARGB(),B.Get_ARGB()));}

	public Ribon(Conectn A,Conectn B)
	{Set(A,B);}
}