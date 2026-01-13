package h3;

import android.content.Context;
import android.os.Build;
import androidx.compose.ui.platform.n0;
import i3.x;
import s.g;
import s.k;
import u3.p;
import v.l;
import v.r3;
import v.v;
import v.x2;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final s.b f2451a = s.c.e(a.d(), 0, 0, 0, 0, a.f(), 0, 0, 0, a.b(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -546, 15, null);

    /* renamed from: b, reason: collision with root package name */
    private static final s.b f2452b = s.c.h(a.c(), 0, 0, 0, 0, a.e(), 0, 0, 0, a.a(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -546, 15, null);

    public static final void b(boolean z4, boolean z5, final p pVar, l lVar, final int i5, final int i6) {
        int i7;
        boolean zA;
        boolean z6;
        boolean z7;
        s.b bVarB;
        final boolean z8;
        final boolean z9;
        n.e(pVar, "content");
        l lVarY = lVar.y(-489707677);
        if ((i5 & 6) == 0) {
            i7 = (((i6 & 1) == 0 && lVarY.c(z4)) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i8 = i6 & 2;
        if (i8 != 0) {
            i7 |= 48;
        } else if ((i5 & 48) == 0) {
            i7 |= lVarY.c(z5) ? 32 : 16;
        }
        if ((i6 & 4) != 0) {
            i7 |= 384;
        } else if ((i5 & 384) == 0) {
            i7 |= lVarY.o(pVar) ? 256 : 128;
        }
        if ((i7 & 147) == 146 && lVarY.C()) {
            lVarY.f();
            z8 = z4;
            z9 = z5;
        } else {
            lVarY.x();
            if ((i5 & 1) == 0 || lVarY.u()) {
                if ((i6 & 1) != 0) {
                    zA = l.b.a(lVarY, 0);
                    i7 &= -15;
                } else {
                    zA = z4;
                }
                if (i8 != 0) {
                    z7 = zA;
                    z6 = true;
                } else {
                    z6 = z5;
                    z7 = zA;
                }
            } else {
                lVarY.f();
                if ((i6 & 1) != 0) {
                    i7 &= -15;
                }
                z7 = z4;
                z6 = z5;
            }
            lVarY.I();
            if (v.L()) {
                v.U(-489707677, i7, -1, "com.example.sample.ui.theme.SampleTheme (Theme.kt:41)");
            }
            lVarY.M(1016792972);
            if (!z6 || Build.VERSION.SDK_INT < 31) {
                bVarB = z7 ? f2451a : f2452b;
            } else {
                Context context = (Context) lVarY.q(n0.g());
                bVarB = z7 ? g.b(context) : g.e(context);
            }
            lVarY.z();
            k.a(bVarB, null, d.a(), pVar, lVarY, ((i7 << 3) & 7168) | 384, 2);
            if (v.L()) {
                v.T();
            }
            z8 = z7;
            z9 = z6;
        }
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new p() { // from class: h3.b
                @Override // u3.p
                public final Object f(Object obj, Object obj2) {
                    return c.c(z8, z9, pVar, i5, i6, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x c(boolean z4, boolean z5, p pVar, int i5, int i6, l lVar, int i7) {
        b(z4, z5, pVar, lVar, x2.a(i5 | 1), i6);
        return x.f2830a;
    }
}
