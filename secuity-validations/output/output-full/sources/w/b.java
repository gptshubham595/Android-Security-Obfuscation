package w;

import java.util.ArrayList;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final v.q f3568a;

    /* renamed from: b, reason: collision with root package name */
    public a f3569b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3570c;

    /* renamed from: f, reason: collision with root package name */
    public int f3573f;

    /* renamed from: g, reason: collision with root package name */
    public int f3574g;

    /* renamed from: l, reason: collision with root package name */
    public int f3579l;

    /* renamed from: d, reason: collision with root package name */
    public final b1.t f3571d = new b1.t();

    /* renamed from: e, reason: collision with root package name */
    public boolean f3572e = true;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f3575h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public int f3576i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f3577j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f3578k = -1;

    public b(v.q qVar, a aVar) {
        this.f3568a = qVar;
        this.f3569b = aVar;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.f3575h;
        if (arrayList.isEmpty()) {
            this.f3574g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        int i4 = this.f3574g;
        if (i4 > 0) {
            l0 l0Var = this.f3569b.f3566a;
            l0Var.F(g0.f3591c);
            l0Var.f3606c[l0Var.f3607d - l0Var.f3604a[l0Var.f3605b - 1].f3595a] = i4;
            this.f3574g = 0;
        }
        ArrayList arrayList = this.f3575h;
        if (arrayList.isEmpty()) {
            return;
        }
        a aVar = this.f3569b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i5 = 0; i5 < size; i5++) {
            objArr[i5] = arrayList.get(i5);
        }
        aVar.getClass();
        if (size != 0) {
            l0 l0Var2 = aVar.f3566a;
            l0Var2.F(k.f3598c);
            o1.b.x(l0Var2, 0, objArr);
        }
        arrayList.clear();
    }

    public final void c() {
        int i4 = this.f3579l;
        if (i4 > 0) {
            int i5 = this.f3576i;
            if (i5 >= 0) {
                b();
                l0 l0Var = this.f3569b.f3566a;
                l0Var.F(y.f3626c);
                int i6 = l0Var.f3607d - l0Var.f3604a[l0Var.f3605b - 1].f3595a;
                int[] iArr = l0Var.f3606c;
                iArr[i6] = i5;
                iArr[i6 + 1] = i4;
                this.f3576i = -1;
            } else {
                int i7 = this.f3578k;
                int i8 = this.f3577j;
                b();
                l0 l0Var2 = this.f3569b.f3566a;
                l0Var2.F(v.f3623c);
                int i9 = l0Var2.f3607d - l0Var2.f3604a[l0Var2.f3605b - 1].f3595a;
                int[] iArr2 = l0Var2.f3606c;
                iArr2[i9 + 1] = i7;
                iArr2[i9] = i8;
                iArr2[i9 + 2] = i4;
                this.f3577j = -1;
                this.f3578k = -1;
            }
            this.f3579l = 0;
        }
    }

    public final void d(boolean z4) {
        v.q qVar = this.f3568a;
        int i4 = z4 ? qVar.G.f3148i : qVar.G.f3146g;
        int i5 = i4 - this.f3573f;
        if (i5 < 0) {
            v.s.c("Tried to seek backward");
        }
        if (i5 > 0) {
            l0 l0Var = this.f3569b.f3566a;
            l0Var.F(d.f3584c);
            l0Var.f3606c[l0Var.f3607d - l0Var.f3604a[l0Var.f3605b - 1].f3595a] = i5;
            this.f3573f = i4;
        }
    }

    public final void e(int i4, int i5) {
        if (i5 > 0) {
            if (!(i4 >= 0)) {
                v.s.c("Invalid remove index " + i4);
            }
            if (this.f3576i == i4) {
                this.f3579l += i5;
                return;
            }
            c();
            this.f3576i = i4;
            this.f3579l = i5;
        }
    }
}
