package androidx.compose.ui.graphics;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import androidx.compose.ui.graphics.c;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {
    public static final BlendMode a(int i5) {
        c.a aVar = c.f254a;
        return c.E(i5, aVar.a()) ? BlendMode.CLEAR : c.E(i5, aVar.x()) ? BlendMode.SRC : c.E(i5, aVar.g()) ? BlendMode.DST : c.E(i5, aVar.B()) ? BlendMode.SRC_OVER : c.E(i5, aVar.k()) ? BlendMode.DST_OVER : c.E(i5, aVar.z()) ? BlendMode.SRC_IN : c.E(i5, aVar.i()) ? BlendMode.DST_IN : c.E(i5, aVar.A()) ? BlendMode.SRC_OUT : c.E(i5, aVar.j()) ? BlendMode.DST_OUT : c.E(i5, aVar.y()) ? BlendMode.SRC_ATOP : c.E(i5, aVar.h()) ? BlendMode.DST_ATOP : c.E(i5, aVar.C()) ? BlendMode.XOR : c.E(i5, aVar.t()) ? BlendMode.PLUS : c.E(i5, aVar.q()) ? BlendMode.MODULATE : c.E(i5, aVar.v()) ? BlendMode.SCREEN : c.E(i5, aVar.s()) ? BlendMode.OVERLAY : c.E(i5, aVar.e()) ? BlendMode.DARKEN : c.E(i5, aVar.o()) ? BlendMode.LIGHTEN : c.E(i5, aVar.d()) ? BlendMode.COLOR_DODGE : c.E(i5, aVar.c()) ? BlendMode.COLOR_BURN : c.E(i5, aVar.m()) ? BlendMode.HARD_LIGHT : c.E(i5, aVar.w()) ? BlendMode.SOFT_LIGHT : c.E(i5, aVar.f()) ? BlendMode.DIFFERENCE : c.E(i5, aVar.l()) ? BlendMode.EXCLUSION : c.E(i5, aVar.r()) ? BlendMode.MULTIPLY : c.E(i5, aVar.n()) ? BlendMode.HUE : c.E(i5, aVar.u()) ? BlendMode.SATURATION : c.E(i5, aVar.b()) ? BlendMode.COLOR : c.E(i5, aVar.p()) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final PorterDuff.Mode b(int i5) {
        c.a aVar = c.f254a;
        return c.E(i5, aVar.a()) ? PorterDuff.Mode.CLEAR : c.E(i5, aVar.x()) ? PorterDuff.Mode.SRC : c.E(i5, aVar.g()) ? PorterDuff.Mode.DST : c.E(i5, aVar.B()) ? PorterDuff.Mode.SRC_OVER : c.E(i5, aVar.k()) ? PorterDuff.Mode.DST_OVER : c.E(i5, aVar.z()) ? PorterDuff.Mode.SRC_IN : c.E(i5, aVar.i()) ? PorterDuff.Mode.DST_IN : c.E(i5, aVar.A()) ? PorterDuff.Mode.SRC_OUT : c.E(i5, aVar.j()) ? PorterDuff.Mode.DST_OUT : c.E(i5, aVar.y()) ? PorterDuff.Mode.SRC_ATOP : c.E(i5, aVar.h()) ? PorterDuff.Mode.DST_ATOP : c.E(i5, aVar.C()) ? PorterDuff.Mode.XOR : c.E(i5, aVar.t()) ? PorterDuff.Mode.ADD : c.E(i5, aVar.v()) ? PorterDuff.Mode.SCREEN : c.E(i5, aVar.s()) ? PorterDuff.Mode.OVERLAY : c.E(i5, aVar.e()) ? PorterDuff.Mode.DARKEN : c.E(i5, aVar.o()) ? PorterDuff.Mode.LIGHTEN : c.E(i5, aVar.q()) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
