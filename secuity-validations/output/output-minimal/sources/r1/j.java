package r1;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import n1.k2;
import n1.m2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final android.view.inputmethod.CursorAnchorInfo.Builder a(android.view.inputmethod.CursorAnchorInfo.Builder r17, int r18, int r19, r1.x r20, n1.k2 r21, o0.g r22) {
        /*
            r0 = r19
            r1 = r20
            r2 = r18
            r3 = r22
            int r4 = r1.a(r2)
            int r5 = r1.a(r0)
            int r6 = r5 - r4
            int r6 = r6 * 4
            float[] r6 = new float[r6]
            n1.l r7 = r21.v()
            long r8 = n1.n2.b(r4, r5)
            r5 = 0
            r7.b(r8, r6, r5)
            r11 = r2
        L23:
            if (r11 >= r0) goto L8b
            int r2 = r1.a(r11)
            int r5 = r2 - r4
            int r5 = r5 * 4
            o0.g r7 = new o0.g
            r8 = r6[r5]
            int r9 = r5 + 1
            r9 = r6[r9]
            int r10 = r5 + 2
            r10 = r6[r10]
            int r5 = r5 + 3
            r5 = r6[r5]
            r7.<init>(r8, r9, r10, r5)
            boolean r5 = r3.l(r7)
            float r8 = r7.e()
            float r9 = r7.h()
            boolean r8 = c(r3, r8, r9)
            if (r8 == 0) goto L64
            float r8 = r7.f()
            float r9 = r7.c()
            boolean r8 = c(r3, r8, r9)
            if (r8 != 0) goto L61
            goto L64
        L61:
            r8 = r21
            goto L67
        L64:
            r5 = r5 | 2
            goto L61
        L67:
            x1.h r2 = r8.c(r2)
            x1.h r9 = x1.h.f6045n
            if (r2 != r9) goto L71
            r5 = r5 | 4
        L71:
            r16 = r5
            float r12 = r7.e()
            float r13 = r7.h()
            float r14 = r7.f()
            float r15 = r7.c()
            r10 = r17
            r10.addCharacterBounds(r11, r12, r13, r14, r15, r16)
            int r11 = r11 + 1
            goto L23
        L8b:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.j.a(android.view.inputmethod.CursorAnchorInfo$Builder, int, int, r1.x, n1.k2, o0.g):android.view.inputmethod.CursorAnchorInfo$Builder");
    }

    public static final CursorAnchorInfo b(CursorAnchorInfo.Builder builder, g0 g0Var, x xVar, k2 k2Var, Matrix matrix, o0.g gVar, o0.g gVar2, boolean z4, boolean z5, boolean z6, boolean z7) {
        builder.reset();
        builder.setMatrix(matrix);
        int iJ = m2.j(g0Var.g());
        builder.setSelectionRange(iJ, m2.i(g0Var.g()));
        if (z4) {
            d(builder, iJ, xVar, k2Var, gVar);
        }
        if (z5) {
            m2 m2VarF = g0Var.f();
            int iJ2 = m2VarF != null ? m2.j(m2VarF.n()) : -1;
            m2 m2VarF2 = g0Var.f();
            int i5 = m2VarF2 != null ? m2.i(m2VarF2.n()) : -1;
            if (iJ2 >= 0 && iJ2 < i5) {
                builder.setComposingText(iJ2, g0Var.h().subSequence(iJ2, i5));
                a(builder, iJ2, i5, xVar, k2Var, gVar);
            }
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 33 && z6) {
            g.a(builder, gVar2);
        }
        if (i6 >= 34 && z7) {
            i.a(builder, k2Var, gVar);
        }
        return builder.build();
    }

    private static final boolean c(o0.g gVar, float f5, float f6) {
        float fE = gVar.e();
        if (f5 > gVar.f() || fE > f5) {
            return false;
        }
        return f6 <= gVar.c() && gVar.h() <= f6;
    }

    private static final CursorAnchorInfo.Builder d(CursorAnchorInfo.Builder builder, int i5, x xVar, k2 k2Var, o0.g gVar) {
        if (i5 < 0) {
            return builder;
        }
        int iA = xVar.a(i5);
        o0.g gVarE = k2Var.e(iA);
        float fK = y3.g.k(gVarE.e(), 0.0f, (int) (k2Var.y() >> 32));
        boolean zC = c(gVar, fK, gVarE.h());
        boolean zC2 = c(gVar, fK, gVarE.c());
        boolean z4 = k2Var.c(iA) == x1.h.f6045n;
        int i6 = (zC || zC2) ? 1 : 0;
        if (!zC || !zC2) {
            i6 |= 2;
        }
        if (z4) {
            i6 |= 4;
        }
        builder.setInsertionMarkerLocation(fK, gVarE.h(), gVarE.c(), gVarE.c(), i6);
        return builder;
    }
}
