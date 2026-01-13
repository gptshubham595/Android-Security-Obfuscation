package com.example.sample;

import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.k0;
import androidx.lifecycle.u0;
import b.j;
import b.k;
import b.l;
import b.m;
import b.o;
import b.p;
import b.q;
import b.r;
import b.w;
import b.x;
import b3.c;
import c1.l1;
import d0.f;
import o1.b;
import p3.g;
import r3.a;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class MainActivity extends j {
    @Override // b.j, a2.a, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i4 = 0;
        w wVar = new w(i4);
        x xVar = new x(0, 0, wVar);
        int i5 = k.f284a;
        int i6 = k.f285b;
        w wVar2 = new w(i4);
        x xVar2 = new x(i5, i6, wVar2);
        View decorView = getWindow().getDecorView();
        g.d(decorView, "getDecorView(...)");
        Resources resources = decorView.getResources();
        g.d(resources, "getResources(...)");
        boolean zBooleanValue = ((Boolean) wVar.h(resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        g.d(resources2, "getResources(...)");
        boolean zBooleanValue2 = ((Boolean) wVar2.h(resources2)).booleanValue();
        a rVar = k.f286c;
        if (rVar == null) {
            int i7 = Build.VERSION.SDK_INT;
            rVar = i7 >= 35 ? new r() : i7 >= 30 ? new q() : i7 >= 29 ? new p() : i7 >= 28 ? new o() : i7 >= 26 ? new m() : new l();
            k.f286c = rVar;
        }
        Window window = getWindow();
        g.d(window, "getWindow(...)");
        rVar.K(xVar, xVar2, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = getWindow();
        g.d(window2, "getWindow(...)");
        rVar.h(window2);
        f fVar = c.f586c;
        ViewGroup.LayoutParams layoutParams = c.a.f641a;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        u0 u0Var = null;
        l1 l1Var = childAt instanceof l1 ? (l1) childAt : null;
        if (l1Var != null) {
            l1Var.setParentCompositionContext(null);
            l1Var.setContent(fVar);
            return;
        }
        l1 l1Var2 = new l1(this);
        l1Var2.setParentCompositionContext(null);
        l1Var2.setContent(fVar);
        View decorView2 = getWindow().getDecorView();
        if (k0.c(decorView2) == null) {
            decorView2.setTag(R.id.view_tree_lifecycle_owner, this);
        }
        View view = decorView2;
        while (true) {
            if (view == null) {
                break;
            }
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            u0 u0Var2 = tag instanceof u0 ? (u0) tag : null;
            if (u0Var2 != null) {
                u0Var = u0Var2;
                break;
            } else {
                Object objU = a.a.u(view);
                view = objU instanceof View ? (View) objU : null;
            }
        }
        if (u0Var == null) {
            decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        }
        if (b.k(decorView2) == null) {
            decorView2.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
        setContentView(l1Var2, c.a.f641a);
    }
}
