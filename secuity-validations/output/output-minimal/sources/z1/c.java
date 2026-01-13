package z1;

import java.util.Arrays;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c implements z1.a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f6255c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public static final int f6256d = 8;

    /* renamed from: a, reason: collision with root package name */
    private final float[] f6257a;

    /* renamed from: b, reason: collision with root package name */
    private final float[] f6258b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(h hVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float b(float f5, float[] fArr, float[] fArr2) {
            float f6;
            float f7;
            float f8;
            float fA;
            float fAbs = Math.abs(f5);
            float fSignum = Math.signum(f5);
            int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
            if (iBinarySearch >= 0) {
                fA = fArr2[iBinarySearch];
            } else {
                int i5 = -(iBinarySearch + 1);
                int i6 = i5 - 1;
                float f9 = 0.0f;
                if (i6 >= fArr.length - 1) {
                    float f10 = fArr[fArr.length - 1];
                    float f11 = fArr2[fArr.length - 1];
                    if (f10 == 0.0f) {
                        return 0.0f;
                    }
                    return f5 * (f11 / f10);
                }
                if (i6 == -1) {
                    f6 = fArr[0];
                    f8 = fArr2[0];
                    f7 = 0.0f;
                } else {
                    f9 = fArr[i6];
                    f6 = fArr[i5];
                    f7 = fArr2[i6];
                    f8 = fArr2[i5];
                }
                fA = d.f6259a.a(f7, f8, f9, f6, fAbs);
            }
            return fSignum * fA;
        }

        private a() {
        }
    }

    public c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f6257a = fArr;
        this.f6258b = fArr2;
    }

    @Override // z1.a
    public float a(float f5) {
        return f6255c.b(f5, this.f6258b, this.f6257a);
    }

    @Override // z1.a
    public float b(float f5) {
        return f6255c.b(f5, this.f6257a, this.f6258b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Arrays.equals(this.f6257a, cVar.f6257a) && Arrays.equals(this.f6258b, cVar.f6258b);
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f6257a) * 31) + Arrays.hashCode(this.f6258b);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f6257a);
        n.d(string, "toString(...)");
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.f6258b);
        n.d(string2, "toString(...)");
        sb.append(string2);
        sb.append('}');
        return sb.toString();
    }
}
