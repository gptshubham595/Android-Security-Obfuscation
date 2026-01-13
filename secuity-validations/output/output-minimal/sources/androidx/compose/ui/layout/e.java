package androidx.compose.ui.layout;

import androidx.compose.ui.layout.n;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class e implements y {

    /* renamed from: b, reason: collision with root package name */
    private final String f331b;

    /* renamed from: c, reason: collision with root package name */
    private final y[] f332c;

    /* renamed from: d, reason: collision with root package name */
    private final n f333d;

    /* renamed from: e, reason: collision with root package name */
    private final n f334e;

    public e(String str, y[] yVarArr) {
        this.f331b = str;
        this.f332c = yVarArr;
        n.a aVar = n.f406a;
        ArrayList arrayList = new ArrayList(yVarArr.length);
        for (y yVar : yVarArr) {
            arrayList.add(yVar.a());
        }
        n[] nVarArr = (n[]) arrayList.toArray(new n[0]);
        this.f333d = p.b(aVar, (n[]) Arrays.copyOf(nVarArr, nVarArr.length));
        n.a aVar2 = n.f406a;
        y[] yVarArr2 = this.f332c;
        ArrayList arrayList2 = new ArrayList(yVarArr2.length);
        for (y yVar2 : yVarArr2) {
            arrayList2.add(yVar2.b());
        }
        n[] nVarArr2 = (n[]) arrayList2.toArray(new n[0]);
        this.f334e = p.b(aVar2, (n[]) Arrays.copyOf(nVarArr2, nVarArr2.length));
    }

    @Override // androidx.compose.ui.layout.y
    public n a() {
        return this.f333d;
    }

    @Override // androidx.compose.ui.layout.y
    public n b() {
        return this.f334e;
    }

    public String toString() {
        String str = this.f331b;
        return str == null ? j3.k.G(this.f332c, null, "innermostOf(", ")", 0, null, null, 57, null) : str;
    }
}
