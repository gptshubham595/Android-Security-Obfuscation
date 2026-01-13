package u1;

import android.graphics.Matrix;
import android.graphics.Shader;
import java.util.List;
import p0.o0;
import p0.p0;
import p0.q0;
import p0.t1;
import p0.u1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {
    public static final void a(n1.l lVar, q0 q0Var, o0 o0Var, float f5, u1 u1Var, x1.j jVar, r0.g gVar, int i5) {
        q0Var.i();
        if (lVar.w().size() <= 1) {
            b(lVar, q0Var, o0Var, f5, u1Var, jVar, gVar, i5);
        } else {
            if (!(o0Var instanceof t1)) {
                throw new i3.l();
            }
            List listW = lVar.w();
            int size = listW.size();
            float fMax = 0.0f;
            float fA = 0.0f;
            for (int i6 = 0; i6 < size; i6++) {
                n1.u uVar = (n1.u) listW.get(i6);
                fA += uVar.e().a();
                fMax = Math.max(fMax, uVar.e().b());
            }
            Shader shaderB = ((t1) o0Var).b(o0.k.d((Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fA) & 4294967295L)));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            List listW2 = lVar.w();
            int size2 = listW2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                n1.u uVar2 = (n1.u) listW2.get(i7);
                uVar2.e().i(q0Var, p0.a(shaderB), f5, u1Var, jVar, gVar, i5);
                q0Var.f(0.0f, uVar2.e().a());
                matrix.setTranslate(0.0f, -uVar2.e().a());
                shaderB.setLocalMatrix(matrix);
            }
        }
        q0Var.h();
    }

    private static final void b(n1.l lVar, q0 q0Var, o0 o0Var, float f5, u1 u1Var, x1.j jVar, r0.g gVar, int i5) {
        List listW = lVar.w();
        int size = listW.size();
        for (int i6 = 0; i6 < size; i6++) {
            n1.u uVar = (n1.u) listW.get(i6);
            uVar.e().i(q0Var, o0Var, f5, u1Var, jVar, gVar, i5);
            q0Var.f(0.0f, uVar.e().a());
        }
    }
}
