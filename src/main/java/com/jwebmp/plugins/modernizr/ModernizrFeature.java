/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.jwebmp.plugins.modernizr;

import com.jwebmp.core.Feature;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;

/**
 * Adds the Modernizr browser script to the page for a component. The script defines the global
 * {@code Modernizr} object, see {@link ModernizrPageConfigurator} for how it is delivered.
 *
 * @author MMagon
 * @version 1.0
 * @since 2013/01/16
 */
public class ModernizrFeature
		extends Feature<ModernizrFeature, JavaScriptPart<?>, ModernizrFeature>
{


	/**
	 * Constructs a new Modernizr feature for a component.
	 * <p>
	 *
	 * @param forComponent the component the feature is added to
	 */
	public ModernizrFeature(IComponentHierarchyBase<?,?> forComponent)
	{
		super("ModernizrFeature");
		setComponent(forComponent);
		getJavascriptReferences().add(ModernizrReferencePool.ModernizrReference.getJavaScriptReference());
	}

	@Override
	protected void assignFunctionsToComponent()
	{
		//Nothing needed
	}
}
