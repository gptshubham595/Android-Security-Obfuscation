package j2;

import android.graphics.RectF;
import android.view.View;
import b1.d1;
import h2.p;
import h2.q0;
import h2.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends p {

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f1836f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f1837g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.f1837g = gVar;
        this.f1836f = new HashMap();
    }

    @Override // h2.p
    public final void b(y yVar) {
        ArrayList arrayList = this.f1837g.f1839b;
        if ((yVar.f1444a.d() & 519) != 0) {
            this.f1836f.remove(yVar);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                c cVar = (c) arrayList.get(size);
                int i4 = cVar.f1829e;
                boolean z4 = i4 > 0;
                int i5 = i4 - 1;
                cVar.f1829e = i5;
                if (z4 && i5 == 0) {
                    cVar.c();
                }
            }
        }
    }

    @Override // h2.p
    public final void c(y yVar) {
        ArrayList arrayList = this.f1837g.f1839b;
        if ((yVar.f1444a.d() & 519) != 0) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((c) arrayList.get(size)).f1829e++;
            }
        }
    }

    @Override // h2.p
    public final q0 d(q0 q0Var, List list) {
        ArrayList arrayList = this.f1837g.f1839b;
        RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
        int i4 = 0;
        for (int size = list.size() - 1; size >= 0; size--) {
            y yVar = (y) list.get(size);
            Integer num = (Integer) this.f1836f.get(yVar);
            if (num != null) {
                int iIntValue = num.intValue();
                float fA = yVar.f1444a.a();
                if ((iIntValue & 1) != 0) {
                    rectF.left = fA;
                }
                if ((iIntValue & 2) != 0) {
                    rectF.top = fA;
                }
                if ((iIntValue & 4) != 0) {
                    rectF.right = fA;
                }
                if ((iIntValue & 8) != 0) {
                    rectF.bottom = fA;
                }
                i4 |= iIntValue;
            }
        }
        c2.b bVarB = c2.b.b(q0Var.f1419a.f(519), q0Var.f1419a.f(64));
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            c cVar = (c) arrayList.get(size2);
            c2.b bVar = cVar.f1828d;
            ArrayList arrayList2 = cVar.f1825a;
            for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
                a aVar = (a) arrayList2.get(size3);
                int i5 = aVar.f1808a;
                if ((i5 & i4) != 0) {
                    b bVar2 = aVar.f1809b;
                    if (!bVar2.f1819d) {
                        bVar2.f1819d = true;
                        d1 d1Var = bVar2.f1824i;
                        if (d1Var != null) {
                            ((View) d1Var.f335f).setVisibility(0);
                        }
                    }
                    if (i5 == 1) {
                        int i6 = bVar.f973a;
                        if (i6 > 0) {
                            aVar.b(bVarB.f973a / i6);
                        }
                        aVar.a(rectF.left);
                    } else if (i5 == 2) {
                        int i7 = bVar.f974b;
                        if (i7 > 0) {
                            aVar.b(bVarB.f974b / i7);
                        }
                        aVar.a(rectF.top);
                    } else if (i5 == 4) {
                        int i8 = bVar.f975c;
                        if (i8 > 0) {
                            aVar.b(bVarB.f975c / i8);
                        }
                        aVar.a(rectF.right);
                    } else if (i5 == 8) {
                        int i9 = bVar.f976d;
                        if (i9 > 0) {
                            aVar.b(bVarB.f976d / i9);
                        }
                        aVar.a(rectF.bottom);
                    }
                }
            }
        }
        return q0Var;
    }

    @Override // h2.p
    public final d1 e(y yVar, d1 d1Var) {
        if ((yVar.f1444a.d() & 519) != 0) {
            c2.b bVar = (c2.b) d1Var.f335f;
            c2.b bVar2 = (c2.b) d1Var.f334e;
            int i4 = bVar.f973a != bVar2.f973a ? 1 : 0;
            if (bVar.f974b != bVar2.f974b) {
                i4 |= 2;
            }
            if (bVar.f975c != bVar2.f975c) {
                i4 |= 4;
            }
            if (bVar.f976d != bVar2.f976d) {
                i4 |= 8;
            }
            this.f1836f.put(yVar, Integer.valueOf(i4));
        }
        return d1Var;
    }
}
