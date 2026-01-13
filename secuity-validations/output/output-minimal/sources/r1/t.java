package r1;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class t implements s {

    /* renamed from: a, reason: collision with root package name */
    private final View f4469a;

    /* renamed from: b, reason: collision with root package name */
    private final i3.g f4470b = i3.h.a(i3.k.f2813o, new a());

    /* renamed from: c, reason: collision with root package name */
    private final k2.i f4471c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {
        a() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final InputMethodManager a() {
            Object systemService = t.this.f4469a.getContext().getSystemService("input_method");
            v3.n.c(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    }

    public t(View view) {
        this.f4469a = view;
        this.f4471c = new k2.i(view);
    }

    private final InputMethodManager d() {
        return (InputMethodManager) this.f4470b.getValue();
    }

    @Override // r1.s
    public void a(CursorAnchorInfo cursorAnchorInfo) {
        d().updateCursorAnchorInfo(this.f4469a, cursorAnchorInfo);
    }

    @Override // r1.s
    public boolean b() {
        return d().isActive(this.f4469a);
    }
}
