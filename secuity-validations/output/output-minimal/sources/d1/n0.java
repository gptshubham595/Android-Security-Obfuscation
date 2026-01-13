package d1;

import d1.g0;
import d1.s0;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    private final g0 f1738a;

    /* renamed from: b, reason: collision with root package name */
    private final o f1739b;

    /* renamed from: c, reason: collision with root package name */
    private final List f1740c;

    public n0(g0 g0Var, o oVar, List list) {
        this.f1738a = g0Var;
        this.f1739b = oVar;
        this.f1740c = list;
    }

    private final boolean b(g0 g0Var) {
        Object obj;
        g0 g0VarX0 = g0Var.x0();
        Object obj2 = null;
        g0.e eVarE0 = g0VarX0 != null ? g0VarX0.e0() : null;
        if (g0Var.v() || (g0Var.y0() != Integer.MAX_VALUE && g0VarX0 != null && g0VarX0.v())) {
            if (g0Var.l0()) {
                List list = this.f1740c;
                int size = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i5);
                    s0.a aVar = (s0.a) obj;
                    if (v3.n.a(aVar.a(), g0Var) && !aVar.c()) {
                        break;
                    }
                    i5++;
                }
                if (obj != null) {
                    return true;
                }
            }
            if (g0Var.x()) {
                return true;
            }
            if (g0Var.l0()) {
                return this.f1739b.e(g0Var) || g0Var.e0() == g0.e.f1668n || (g0VarX0 != null && g0VarX0.l0()) || ((g0VarX0 != null && g0VarX0.g0()) || eVarE0 == g0.e.f1667m);
            }
            if (g0Var.d0()) {
                if (!this.f1739b.e(g0Var) && g0VarX0 != null && !g0VarX0.l0() && !g0VarX0.d0() && eVarE0 != g0.e.f1667m && eVarE0 != g0.e.f1669o) {
                    List list2 = this.f1740c;
                    int size2 = list2.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size2) {
                            if (g0Var.e0() == g0.e.f1667m) {
                                break;
                            }
                            return false;
                        }
                        if (v3.n.a(((s0.a) list2.get(i6)).a(), g0Var)) {
                            break;
                        }
                        i6++;
                    }
                }
                return true;
            }
        }
        if (v3.n.a(g0Var.U0(), Boolean.TRUE)) {
            if (g0Var.g0()) {
                List list3 = this.f1740c;
                int size3 = list3.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size3) {
                        break;
                    }
                    Object obj3 = list3.get(i7);
                    s0.a aVar2 = (s0.a) obj3;
                    if (v3.n.a(aVar2.a(), g0Var) && aVar2.c()) {
                        obj2 = obj3;
                        break;
                    }
                    i7++;
                }
                if (obj2 != null) {
                    return true;
                }
            }
            if (g0Var.g0()) {
                return this.f1739b.f(g0Var, true) || (g0VarX0 != null && g0VarX0.g0()) || eVarE0 == g0.e.f1668n || (g0VarX0 != null && g0VarX0.l0() && v3.n.a(g0Var.i0(), g0Var));
            }
            if (g0Var.f0() && !this.f1739b.f(g0Var, true) && g0VarX0 != null && !g0VarX0.g0() && !g0VarX0.f0() && eVarE0 != g0.e.f1668n && eVarE0 != g0.e.f1670p && (!g0VarX0.d0() || !v3.n.a(g0Var.i0(), g0Var))) {
                return false;
            }
        }
        return true;
    }

    private final boolean c(g0 g0Var) {
        if (!b(g0Var)) {
            return false;
        }
        List listO = g0Var.O();
        int size = listO.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (!c((g0) listO.get(i5))) {
                return false;
            }
        }
        return true;
    }

    private final String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tree state:");
        v3.n.d(sb, "append(...)");
        sb.append('\n');
        v3.n.d(sb, "append(...)");
        e(this, sb, this.f1738a, 0);
        return sb.toString();
    }

    private static final void e(n0 n0Var, StringBuilder sb, g0 g0Var, int i5) {
        String strF = n0Var.f(g0Var);
        if (strF.length() > 0) {
            for (int i6 = 0; i6 < i5; i6++) {
                sb.append("..");
            }
            sb.append(strF);
            v3.n.d(sb, "append(...)");
            sb.append('\n');
            v3.n.d(sb, "append(...)");
            i5++;
        }
        List listO = g0Var.O();
        int size = listO.size();
        for (int i7 = 0; i7 < size; i7++) {
            e(n0Var, sb, (g0) listO.get(i7), i5);
        }
    }

    private final String f(g0 g0Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(g0Var);
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        sb2.append(g0Var.e0());
        sb2.append(']');
        sb.append(sb2.toString());
        if (!g0Var.v()) {
            sb.append("[!isPlaced]");
        }
        sb.append("[measuredByParent=" + g0Var.n0() + ']');
        if (!b(g0Var)) {
            sb.append("[INCONSISTENT]");
        }
        return sb.toString();
    }

    public final void a() {
        if (c(this.f1738a)) {
            return;
        }
        System.out.println((Object) d());
        throw new IllegalStateException("Inconsistency found!");
    }
}
