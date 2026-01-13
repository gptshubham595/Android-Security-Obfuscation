package c3;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import c1.s0;
import d0.f;
import d3.n;
import o3.e;
import s.c0;
import s.k;
import v.q;
import v.r1;
import v.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final s.b f999a = s.d.a(a.f991a, 0, 0, 0, 0, a.f992b, 0, 0, 0, a.f993c, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -546, 15);

    /* renamed from: b, reason: collision with root package name */
    public static final s.b f1000b = s.d.b(a.f994d, 0, 0, 0, 0, a.f995e, 0, 0, 0, a.f996f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -546, 15);

    public static final void a(boolean z4, boolean z5, q qVar, final int i4) {
        final boolean z6;
        boolean z7;
        s.b bVarA;
        int i5;
        s.b bVarB;
        f fVar = b3.c.f584a;
        qVar.U(-489707677);
        if (((i4 | 50) & 147) == 146 && qVar.y()) {
            qVar.P();
            z6 = z5;
        } else {
            qVar.Q(-127, null, 0, null);
            if ((i4 & 1) == 0 || qVar.w()) {
                z6 = true;
                z7 = (((Configuration) qVar.h(s0.f819a)).uiMode & 48) == 32;
            } else {
                qVar.P();
                z7 = z4;
                z6 = z5;
            }
            qVar.o();
            qVar.T(1016792972);
            if (!z6 || (i5 = Build.VERSION.SDK_INT) < 31) {
                z4 = z7;
                bVarA = z4 ? f999a : f1000b;
            } else {
                Context context = (Context) qVar.h(s0.f820b);
                s.a aVar = s.a.f2657a;
                if (!z7) {
                    z4 = z7;
                    if (i5 >= 34) {
                        bVarB = s.d.b(aVar.a(context, R.color.system_primary_light), aVar.a(context, R.color.system_on_primary_light), aVar.a(context, R.color.system_primary_container_light), aVar.a(context, R.color.system_on_primary_container_light), aVar.a(context, R.color.system_primary_dark), aVar.a(context, R.color.system_secondary_light), aVar.a(context, R.color.system_on_secondary_light), aVar.a(context, R.color.system_secondary_container_light), aVar.a(context, R.color.system_on_secondary_container_light), aVar.a(context, R.color.system_tertiary_light), aVar.a(context, R.color.system_on_tertiary_light), aVar.a(context, R.color.system_tertiary_container_light), aVar.a(context, R.color.system_on_tertiary_container_light), aVar.a(context, R.color.system_background_light), aVar.a(context, R.color.system_on_background_light), aVar.a(context, R.color.system_surface_light), aVar.a(context, R.color.system_on_surface_light), aVar.a(context, R.color.system_surface_variant_light), aVar.a(context, R.color.system_on_surface_variant_light), aVar.a(context, R.color.system_primary_light), aVar.a(context, R.color.system_surface_dark), aVar.a(context, R.color.system_on_surface_dark), aVar.a(context, R.color.system_outline_light), aVar.a(context, R.color.system_outline_variant_light), 0L, aVar.a(context, R.color.system_surface_bright_light), aVar.a(context, R.color.system_surface_container_light), aVar.a(context, R.color.system_surface_container_high_light), aVar.a(context, R.color.system_surface_container_highest_light), aVar.a(context, R.color.system_surface_container_low_light), aVar.a(context, R.color.system_surface_container_lowest_light), aVar.a(context, R.color.system_surface_dim_light), 331350016, 0);
                    } else {
                        c0 c0VarL = o.d.l(context);
                        long j4 = c0VarL.f2732y;
                        long j5 = c0VarL.f2729v;
                        long j6 = c0VarL.f2730w;
                        long j7 = c0VarL.B;
                        long j8 = c0VarL.f2731x;
                        long j9 = c0VarL.F;
                        long j10 = c0VarL.C;
                        long j11 = c0VarL.D;
                        long j12 = c0VarL.I;
                        long j13 = c0VarL.M;
                        long j14 = c0VarL.J;
                        long j15 = c0VarL.K;
                        long j16 = c0VarL.P;
                        long j17 = c0VarL.f2709b;
                        long j18 = c0VarL.f2725r;
                        long j19 = c0VarL.f2714g;
                        bVarB = s.d.b(j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j17, j18, j19, c0VarL.f2719l, j4, c0VarL.f2722o, c0VarL.f2711d, c0VarL.f2718k, c0VarL.f2716i, c0VarL.f2728u, j17, c0VarL.f2712e, c0VarL.f2713f, j19, c0VarL.f2710c, c0VarL.f2708a, c0VarL.f2715h, 62914560, 0);
                    }
                    bVarA = bVarB;
                } else if (i5 >= 34) {
                    bVarA = s.d.a(aVar.a(context, R.color.system_primary_dark), aVar.a(context, R.color.system_on_primary_dark), aVar.a(context, R.color.system_primary_container_dark), aVar.a(context, R.color.system_on_primary_container_dark), aVar.a(context, R.color.system_primary_light), aVar.a(context, R.color.system_secondary_dark), aVar.a(context, R.color.system_on_secondary_dark), aVar.a(context, R.color.system_secondary_container_dark), aVar.a(context, R.color.system_on_secondary_container_dark), aVar.a(context, R.color.system_tertiary_dark), aVar.a(context, R.color.system_on_tertiary_dark), aVar.a(context, R.color.system_tertiary_container_dark), aVar.a(context, R.color.system_on_tertiary_container_dark), aVar.a(context, R.color.system_background_dark), aVar.a(context, R.color.system_on_background_dark), aVar.a(context, R.color.system_surface_dark), aVar.a(context, R.color.system_on_surface_dark), aVar.a(context, R.color.system_surface_variant_dark), aVar.a(context, R.color.system_on_surface_variant_dark), aVar.a(context, R.color.system_primary_dark), aVar.a(context, R.color.system_surface_light), aVar.a(context, R.color.system_on_surface_light), aVar.a(context, R.color.system_outline_dark), aVar.a(context, R.color.system_outline_variant_dark), 0L, aVar.a(context, R.color.system_surface_bright_dark), aVar.a(context, R.color.system_surface_container_dark), aVar.a(context, R.color.system_surface_container_high_dark), aVar.a(context, R.color.system_surface_container_highest_dark), aVar.a(context, R.color.system_surface_container_low_dark), aVar.a(context, R.color.system_surface_container_lowest_dark), aVar.a(context, R.color.system_surface_dim_dark), 331350016, 0);
                    z4 = z7;
                } else {
                    c0 c0VarL2 = o.d.l(context);
                    long j20 = c0VarL2.f2731x;
                    long j21 = c0VarL2.A;
                    long j22 = c0VarL2.f2733z;
                    long j23 = c0VarL2.f2730w;
                    long j24 = c0VarL2.f2732y;
                    z4 = z7;
                    long j25 = c0VarL2.E;
                    long j26 = c0VarL2.H;
                    long j27 = c0VarL2.G;
                    long j28 = c0VarL2.D;
                    long j29 = c0VarL2.L;
                    long j30 = c0VarL2.O;
                    long j31 = c0VarL2.N;
                    long j32 = c0VarL2.K;
                    long j33 = c0VarL2.f2726s;
                    long j34 = c0VarL2.f2714g;
                    long j35 = c0VarL2.f2719l;
                    bVarA = s.d.a(j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j33, j34, j35, c0VarL2.f2716i, j20, j34, c0VarL2.f2722o, c0VarL2.f2717j, j35, c0VarL2.f2728u, c0VarL2.f2720m, c0VarL2.f2724q, c0VarL2.f2723p, c0VarL2.f2721n, c0VarL2.f2725r, c0VarL2.f2727t, j33, 62914560, 0);
                }
            }
            qVar.n(false);
            k.a(bVarA, null, d.f1001a, qVar, 3456);
        }
        final boolean z8 = z4;
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new e(i4, z8, z6) { // from class: c3.b

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f997d;

                /* renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f998e;

                {
                    f fVar2 = b3.c.f584a;
                    this.f997d = z8;
                    this.f998e = z6;
                }

                @Override // o3.e
                public final Object g(Object obj, Object obj2) {
                    f fVar2 = b3.c.f584a;
                    ((Integer) obj2).getClass();
                    int iP = y.p(385);
                    c.a(this.f997d, this.f998e, (q) obj, iP);
                    return n.f1059a;
                }
            };
        }
    }
}
