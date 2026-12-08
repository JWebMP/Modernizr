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

/**
 * The input section
 *
 * @author GedMarc
 * @version 1.0
 * @since Nov 21, 2016
 */
@SuppressWarnings("unchecked")
public class ModernizrInputDto<J extends ModernizrInputDto<J>>
{

	private Boolean autocomplete;
	private Boolean autofocus;
	private Boolean list;
	private Boolean placeholder;
	private Boolean max;
	private Boolean min;
	private Boolean multiple;
	private Boolean pattern;
	private Boolean required;
	private Boolean step;

	/**
	 * Constructs a new input dto
	 */
	public ModernizrInputDto()
	{
		//Nothing needed
	}

	/**
	 * Returns if autocomplete is available
	 *
	 * @return
	 */
	public Boolean getAutocomplete()
	{
		return autocomplete;
	}

	/**
	 * Sets if auto complete is available
	 *
	 * @param autocomplete
	 */
	public J setAutocomplete(Boolean autocomplete)
	{
		this.autocomplete = autocomplete;
		return (J) this;
	}

	/**
	 * Gets if auto focus is available
	 *
	 * @return
	 */
	public Boolean getAutofocus()
	{
		return autofocus;
	}

	/**
	 * Sets if auto focus is available
	 *
	 * @param autofocus
	 */
	public J setAutofocus(Boolean autofocus)
	{
		this.autofocus = autofocus;
		return (J) this;
	}

	/**
	 * Gets if list is available
	 *
	 * @return
	 */
	public Boolean getList()
	{
		return list;
	}

	/**
	 * Sets if list is available
	 *
	 * @param list
	 */
	public J setList(Boolean list)
	{
		this.list = list;
		return (J) this;
	}

	/**
	 * Gets if place holder is available
	 *
	 * @return
	 */
	public Boolean getPlaceholder()
	{
		return placeholder;
	}

	/**
	 * Sets if place holder is available
	 *
	 * @param placeholder
	 */
	public J setPlaceholder(Boolean placeholder)
	{
		this.placeholder = placeholder;
		return (J) this;
	}

	/**
	 * Gets if max is available
	 *
	 * @return
	 */
	public Boolean getMax()
	{
		return max;
	}

	/**
	 * Sets if max is available
	 *
	 * @param max
	 */
	public J setMax(Boolean max)
	{
		this.max = max;
		return (J) this;
	}

	/**
	 * Gets the min
	 *
	 * @return
	 */
	public Boolean getMin()
	{
		return min;
	}

	/**
	 * Sets min
	 *
	 * @param min
	 */
	public J setMin(Boolean min)
	{
		this.min = min;
		return (J) this;
	}

	/**
	 * Gets multiple
	 *
	 * @return
	 */
	public Boolean getMultiple()
	{
		return multiple;
	}

	/**
	 * Sets multiple
	 *
	 * @param multiple
	 */
	public J setMultiple(Boolean multiple)
	{
		this.multiple = multiple;
		return (J) this;
	}

	/**
	 * Gets the pattern
	 *
	 * @return
	 */
	public Boolean getPattern()
	{
		return pattern;
	}

	/**
	 * Sets the pattern
	 *
	 * @param pattern
	 */
	public J setPattern(Boolean pattern)
	{
		this.pattern = pattern;
		return (J) this;
	}

	/**
	 * Gets required
	 *
	 * @return
	 */
	public Boolean getRequired()
	{
		return required;
	}

	/**
	 * Sets required
	 *
	 * @param required
	 */
	public J setRequired(Boolean required)
	{
		this.required = required;
		return (J) this;
	}

	/**
	 * Gets step
	 *
	 * @return
	 */
	public Boolean getStep()
	{
		return step;
	}

	/**
	 * Set step
	 *
	 * @param step
	 */
	public J setStep(Boolean step)
	{
		this.step = step;
		return (J) this;
	}

}
