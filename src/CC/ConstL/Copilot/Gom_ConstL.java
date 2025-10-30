package CC.ConstL.Copilot;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.$.Q$.Point$;
import CC.ConstL.ConstLAtn;
import        CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;

import java.util.     List;
import java.util.ArrayList;

import static CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr.Sort_By_Parnt;
import static CC.List.FrEch.FrEch;

public interface Gom_ConstL
		 extends	 ConstLAtn<NOd,Conectn>,RL_LOc_Havr
{
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default List<NOd> Get_DsNdntg()
	{
		List<NOd>     DsNdntg=new ArrayList<>(Get_NOdg().values());
		Sort_By_Parnt(DsNdntg);

		return        DsNdntg;
	}
	@Override @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default void FrEch_DsNdnt(Point$<NOd> Do)
	{	FrEch(Get_DsNdntg(),Do);   }
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default List<NOd> Get_Childrn()
	{
		List<NOd>       DsNdntg=Get_DsNdntg();
		List<NOd>       Childrn=new ArrayList<>();
		for( NOd DsNdnt:DsNdntg)
		{
			if(             DsNdnt.Get_ConstL_PArnt()==null)
			{	Childrn.add(DsNdnt);   }
		}

//		out.println("Got "+Childrn.size()+" children: "+Childrn+'.');
		return Childrn;
	}
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default NOd Reg_NOd(RL_LOc_Havr Gom_Parnt,NOd ConstL_Parnt,
									String NAm,String DisplA,Object Typ_SOrc,Object LOc_SOrc)
	{
		return Reg_NOd(new NOd(Gom_Parnt,ConstL_Parnt,
							   NAm,DisplA,Typ_SOrc,LOc_SOrc));
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default NOd Reg_NOd(RL_LOc_Havr Gom_Parnt,NOd ConstL_Parnt,
							String NAm,Object Typ_SOrc,Object LOc_SOrc)
		{
			return Reg_NOd(new NOd(Gom_Parnt,ConstL_Parnt,
								   NAm,Typ_SOrc,LOc_SOrc));
		}
	@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
	default NOd Reg_NOd(NOd Parnt,
						String NAm,String DisplA,Object Typ_SOrc,Object LOc_SOrc)
	{
		return Reg_NOd(new NOd(Parnt,
							   NAm,DisplA,Typ_SOrc,LOc_SOrc));
	}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		default NOd Reg_NOd(NOd Parnt,
							String NAm,Object Typ_SOrc,Object LOc_SOrc)
		{
			return Reg_NOd(new NOd(Parnt,
								   NAm,Typ_SOrc,LOc_SOrc));
		}

	@Override @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
	default Conectn MAk_Conectn(Object Typ,Object A,Object B)
	{	return      new Conectn(Typ,this, A,       B);   }
}