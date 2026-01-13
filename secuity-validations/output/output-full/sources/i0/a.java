package i0;

import android.graphics.Typeface;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import c1.i0;
import c1.w;
import java.nio.ByteBuffer;
import m2.t;
import m2.u;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a implements f {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1608a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1609b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1610c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1611d;

    public a(w wVar, j jVar) {
        this.f1608a = wVar;
        this.f1609b = jVar;
        AutofillManager autofillManagerE = i0.e(wVar.getContext().getSystemService(i0.i()));
        if (autofillManagerE == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f1610c = autofillManagerE;
        wVar.setImportantForAutofill(1);
        e1.a aVarQ = a.a.q(wVar);
        AutofillId autofillIdC = aVarQ != null ? i0.c(aVarQ.f1112a) : null;
        if (autofillIdC == null) {
            throw b1.c.d("Required value was null.");
        }
        this.f1611d = autofillIdC;
    }

    public a(Typeface typeface, n2.b bVar) {
        int i4;
        int i5;
        int i6;
        int i7;
        this.f1611d = typeface;
        this.f1608a = bVar;
        this.f1610c = new t(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i8 = iA + bVar.f1279d;
            i4 = ((ByteBuffer) bVar.f1282g).getInt(((ByteBuffer) bVar.f1282g).getInt(i8) + i8);
        } else {
            i4 = 0;
        }
        this.f1609b = new char[i4 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i9 = iA2 + bVar.f1279d;
            i5 = ((ByteBuffer) bVar.f1282g).getInt(((ByteBuffer) bVar.f1282g).getInt(i9) + i9);
        } else {
            i5 = 0;
        }
        for (int i10 = 0; i10 < i5; i10++) {
            u uVar = new u(this, i10);
            n2.a aVarB = uVar.b();
            int iA3 = aVarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) aVarB.f1282g).getInt(iA3 + aVarB.f1279d) : 0, (char[]) this.f1609b, i10 * 2);
            n2.a aVarB2 = uVar.b();
            int iA4 = aVarB2.a(16);
            if (iA4 != 0) {
                int i11 = iA4 + aVarB2.f1279d;
                i6 = ((ByteBuffer) aVarB2.f1282g).getInt(((ByteBuffer) aVarB2.f1282g).getInt(i11) + i11);
            } else {
                i6 = 0;
            }
            if (i6 > 0) {
                t tVar = (t) this.f1610c;
                n2.a aVarB3 = uVar.b();
                int iA5 = aVarB3.a(16);
                if (iA5 != 0) {
                    int i12 = iA5 + aVarB3.f1279d;
                    i7 = ((ByteBuffer) aVarB3.f1282g).getInt(((ByteBuffer) aVarB3.f1282g).getInt(i12) + i12);
                } else {
                    i7 = 0;
                }
                tVar.a(uVar, 0, i7 - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }
}
