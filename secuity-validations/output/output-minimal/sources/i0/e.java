package i0;

import i0.d;
import y1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e implements d {

    /* renamed from: b, reason: collision with root package name */
    private final float f2721b;

    /* renamed from: c, reason: collision with root package name */
    private final float f2722c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements d.b {

        /* renamed from: a, reason: collision with root package name */
        private final float f2723a;

        public a(float f5) {
            this.f2723a = f5;
        }

        @Override // i0.d.b
        public int a(int i5, int i6, s sVar) {
            return Math.round(((i6 - i5) / 2.0f) * (1 + (sVar == s.f6144m ? this.f2723a : (-1) * this.f2723a)));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f2723a, ((a) obj).f2723a) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.f2723a);
        }

        public String toString() {
            return "Horizontal(bias=" + this.f2723a + ')';
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements d.c {

        /* renamed from: a, reason: collision with root package name */
        private final float f2724a;

        public b(float f5) {
            this.f2724a = f5;
        }

        @Override // i0.d.c
        public int a(int i5, int i6) {
            return Math.round(((i6 - i5) / 2.0f) * (1 + this.f2724a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Float.compare(this.f2724a, ((b) obj).f2724a) == 0;
        }

        public int hashCode() {
            return Float.hashCode(this.f2724a);
        }

        public String toString() {
            return "Vertical(bias=" + this.f2724a + ')';
        }
    }

    public e(float f5, float f6) {
        this.f2721b = f5;
        this.f2722c = f6;
    }

    @Override // i0.d
    public long a(long j5, long j6, s sVar) {
        float f5 = (((int) (j6 >> 32)) - ((int) (j5 >> 32))) / 2.0f;
        float f6 = (((int) (j6 & 4294967295L)) - ((int) (j5 & 4294967295L))) / 2.0f;
        float f7 = 1;
        return y1.m.d((Math.round(f5 * ((sVar == s.f6144m ? this.f2721b : (-1) * this.f2721b) + f7)) << 32) | (Math.round(f6 * (f7 + this.f2722c)) & 4294967295L));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f2721b, eVar.f2721b) == 0 && Float.compare(this.f2722c, eVar.f2722c) == 0;
    }

    public int hashCode() {
        return (Float.hashCode(this.f2721b) * 31) + Float.hashCode(this.f2722c);
    }

    public String toString() {
        return "BiasAlignment(horizontalBias=" + this.f2721b + ", verticalBias=" + this.f2722c + ')';
    }
}
