package h0;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class m extends RuntimeException {

    /* renamed from: m, reason: collision with root package name */
    private final List f2394m;

    public m(List list) {
        this.f2394m = list;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append("Composition stack when thrown:");
        v3.n.d(sb, "append(...)");
        sb.append('\n');
        v3.n.d(sb, "append(...)");
        d.a(sb, this.f2394m);
        String string = sb.toString();
        v3.n.d(string, "toString(...)");
        return string;
    }
}
