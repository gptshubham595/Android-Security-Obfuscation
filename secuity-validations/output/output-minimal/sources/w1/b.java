package w1;

import android.graphics.Paint;
import p0.w1;
import p0.x1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {
    public static final Paint.Cap a(int i5) {
        w1.a aVar = w1.f4071a;
        return w1.e(i5, aVar.a()) ? Paint.Cap.BUTT : w1.e(i5, aVar.b()) ? Paint.Cap.ROUND : w1.e(i5, aVar.c()) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    public static final Paint.Join b(int i5) {
        x1.a aVar = x1.f4090a;
        return x1.e(i5, aVar.b()) ? Paint.Join.MITER : x1.e(i5, aVar.c()) ? Paint.Join.ROUND : x1.e(i5, aVar.a()) ? Paint.Join.BEVEL : Paint.Join.MITER;
    }
}
