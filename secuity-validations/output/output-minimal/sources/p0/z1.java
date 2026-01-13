package p0;

import android.graphics.Matrix;
import android.graphics.Shader;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class z1 {

    /* renamed from: a, reason: collision with root package name */
    private Matrix f4094a;

    /* renamed from: b, reason: collision with root package name */
    private Shader f4095b;

    private final Matrix b() {
        Matrix matrix = this.f4094a;
        if (matrix != null) {
            return matrix;
        }
        Matrix matrix2 = new Matrix();
        this.f4094a = matrix2;
        return matrix2;
    }

    public final Shader a() {
        return this.f4095b;
    }

    public final void c(Shader shader) {
        Matrix matrix = this.f4094a;
        if (matrix != null && shader != null) {
            shader.setLocalMatrix(matrix);
        }
        this.f4095b = shader;
    }

    public final void d(float[] fArr) {
        Matrix matrix;
        if (fArr == null) {
            matrix = null;
            this.f4094a = null;
        } else {
            Matrix matrixB = b();
            j0.a(matrixB, fArr);
            matrix = matrixB;
        }
        Shader shader = this.f4095b;
        if (shader != null) {
            shader.setLocalMatrix(matrix);
        }
    }
}
