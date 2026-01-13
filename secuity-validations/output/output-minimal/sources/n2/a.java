package n2;

import android.graphics.drawable.ColorDrawable;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class a extends b {

    /* renamed from: p, reason: collision with root package name */
    private final ColorDrawable f3736p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f3737q;

    /* renamed from: r, reason: collision with root package name */
    private int f3738r;

    public a(int i5) {
        super(i5);
        this.f3736p = new ColorDrawable();
        this.f3738r = 0;
    }

    private void q(int i5) {
        if (this.f3738r != i5) {
            this.f3738r = i5;
            this.f3736p.setColor(i5);
            i(this.f3736p);
        }
    }

    @Override // n2.b
    void a(int i5) {
        if (this.f3737q) {
            return;
        }
        q(i5);
    }

    @Override // n2.b
    boolean g() {
        return true;
    }

    public void p(int i5) {
        this.f3737q = true;
        q(i5);
    }

    public a(int i5, int i6) {
        this(i5);
        p(i6);
    }
}
