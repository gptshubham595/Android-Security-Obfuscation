package g0;

import e3.y;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends RuntimeException {

    /* renamed from: d, reason: collision with root package name */
    public final List f1309d;

    public e(List list) {
        this.f1309d = list;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        f3.b bVar = new f3.b(10);
        List list = this.f1309d;
        p3.g.e(list, "<this>");
        y yVar = new y(list);
        if (yVar.a() > 0) {
            ((a) yVar.get(0)).getClass();
            throw null;
        }
        bVar.f();
        bVar.f1275f = true;
        if (bVar.f1274e <= 0) {
            bVar = f3.b.f1272g;
        }
        p3.g.e(bVar, "<this>");
        y yVar2 = new y(bVar);
        int iA = yVar2.a();
        for (int i4 = 0; i4 < iA; i4++) {
            sb.append("\tat " + ((String) yVar2.get(i4)));
            sb.append('\n');
        }
        String string = sb.toString();
        p3.g.d(string, "toString(...)");
        return string;
    }
}
